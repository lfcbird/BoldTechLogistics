const api = async (url, options = {}) => {
    const res = await fetch(url, {
        headers: { "Content-Type": "application/json", ...(options.headers || {}) },
        ...options
    });
    if (!res.ok) {
        const err = await res.json().catch(() => ({ error: "Request failed" }));
        throw new Error(err.error || "Request failed");
    }
    return res.json();
};

const content = document.getElementById("content");
const pageTitle = document.getElementById("pageTitle");

document.getElementById("loginBtn").addEventListener("click", async () => {
    try {
        const result = await api("/api/auth/login", {
            method: "POST",
            body: JSON.stringify({ email: "admin@boldtech.local", password: "admin123" })
        });
        localStorage.setItem("demoToken", result.token);
        document.getElementById("loginStatus").textContent = "Logged in: " + result.email;
        alert("Demo login successful.");
    } catch (e) {
        alert(e.message);
    }
});

document.querySelectorAll(".nav").forEach(btn => {
    btn.addEventListener("click", () => {
        document.querySelectorAll(".nav").forEach(b => b.classList.remove("active"));
        btn.classList.add("active");
        loadPage(btn.dataset.page);
    });
});

const statusBadge = s => `<span class="status">${s}</span>`;

async function loadDashboard() {
    const summary = await api("/api/dashboard/summary");
    const orders = await api("/api/orders");
    const dispatches = await api("/api/dispatches");
    content.innerHTML = `
        <div class="grid cards">
            ${kpi("Customers", summary.customers, "Active customer records")}
            ${kpi("Orders", summary.orders, "Transport orders tracked")}
            ${kpi("Dispatches", summary.dispatches, "Assigned dispatches")}
            ${kpi("Documents", summary.documents, "Documents organized")}
            ${kpi("Notifications", summary.notifications, "Customer updates")}
        </div>
        <div class="grid two" style="margin-top:16px;">
            <div class="card">
                <div class="section-title"><h3>Recent Orders</h3><span class="pill">Live API</span></div>
                ${ordersTable(orders)}
            </div>
            <div class="card">
                <div class="section-title"><h3>Dispatch Activity</h3><span class="pill">${dispatches.length} records</span></div>
                <div class="pill-row">
                    ${dispatches.map(d => `<span class="pill">#${d.id} ${d.status}</span>`).join("") || "<p>No dispatches yet.</p>"}
                </div>
            </div>
        </div>`;
}

function kpi(title, value, note) {
    return `<div class="card">
        <div class="kpi-title">${title}</div>
        <div class="kpi-value">${value}</div>
        <div class="kpi-note">${note}</div>
    </div>`;
}

function ordersTable(orders) {
    return `<table>
        <thead><tr><th>ID</th><th>Customer</th><th>Pickup</th><th>Delivery</th><th>Status</th></tr></thead>
        <tbody>${orders.map(o => `
            <tr>
                <td>#${o.id}</td>
                <td>${o.customer?.companyName || ""}</td>
                <td>${o.pickupAddress}</td>
                <td>${o.deliveryAddress}</td>
                <td>${statusBadge(o.status)}</td>
            </tr>`).join("")}</tbody>
    </table>`;
}

async function loadCustomers() {
    const customers = await api("/api/customers");
    content.innerHTML = `
        <div class="card">
            <div class="section-title"><h3>Add Customer</h3><span class="pill">Customer Management</span></div>
            <form class="form" id="customerForm">
                <input name="companyName" placeholder="Company Name" required />
                <input name="contactName" placeholder="Contact Name" />
                <input name="phone" placeholder="Phone" />
                <input name="email" placeholder="Email" />
                <input name="address" placeholder="Address" style="grid-column:1/-1;" />
                <button class="primary-btn" type="submit">Create Customer</button>
            </form>
            ${customersTable(customers)}
        </div>`;
    document.getElementById("customerForm").addEventListener("submit", async e => {
        e.preventDefault();
        const data = Object.fromEntries(new FormData(e.target));
        await api("/api/customers", { method: "POST", body: JSON.stringify(data) });
        loadPage("customers");
    });
}

function customersTable(customers) {
    return `<table><thead><tr><th>ID</th><th>Company</th><th>Contact</th><th>Phone</th><th>Email</th></tr></thead>
    <tbody>${customers.map(c => `<tr><td>#${c.id}</td><td>${c.companyName}</td><td>${c.contactName || ""}</td><td>${c.phone || ""}</td><td>${c.email || ""}</td></tr>`).join("")}</tbody></table>`;
}

async function loadOrders() {
    const customers = await api("/api/customers");
    const orders = await api("/api/orders");
    content.innerHTML = `
        <div class="card">
            <div class="section-title"><h3>Create Order</h3><span class="pill">Order Workflow</span></div>
            <form class="form" id="orderForm">
                <select name="customerId" required>
                    <option value="">Select Customer</option>
                    ${customers.map(c => `<option value="${c.id}">${c.companyName}</option>`).join("")}
                </select>
                <input name="pickupAddress" placeholder="Pickup Address" required />
                <input name="deliveryAddress" placeholder="Delivery Address" required />
                <button class="primary-btn" type="submit">Create Order</button>
            </form>
            ${ordersTable(orders)}
        </div>`;
    document.getElementById("orderForm").addEventListener("submit", async e => {
        e.preventDefault();
        const data = Object.fromEntries(new FormData(e.target));
        data.customerId = Number(data.customerId);
        await api("/api/orders", { method: "POST", body: JSON.stringify(data) });
        loadPage("orders");
    });
}

async function loadDispatches() {
    const orders = await api("/api/orders");
    const drivers = await api("/api/drivers");
    const vehicles = await api("/api/vehicles");
    const dispatches = await api("/api/dispatches");
    content.innerHTML = `
        <div class="card">
            <div class="section-title"><h3>Create Dispatch</h3><span class="pill">Driver & Vehicle Assignment</span></div>
            <form class="form" id="dispatchForm">
                <select name="orderId" required><option value="">Select Order</option>${orders.map(o => `<option value="${o.id}">#${o.id} - ${o.customer?.companyName || ""}</option>`).join("")}</select>
                <select name="driverId" required><option value="">Select Driver</option>${drivers.map(d => `<option value="${d.id}">${d.name}</option>`).join("")}</select>
                <select name="vehicleId" required><option value="">Select Vehicle</option>${vehicles.map(v => `<option value="${v.id}">${v.plateNo} - ${v.type}</option>`).join("")}</select>
                <button class="primary-btn" type="submit">Create Dispatch</button>
            </form>
            <table><thead><tr><th>ID</th><th>Order</th><th>Driver</th><th>Vehicle</th><th>Status</th></tr></thead>
            <tbody>${dispatches.map(d => `<tr><td>#${d.id}</td><td>#${d.order?.id || ""}</td><td>${d.driver?.name || ""}</td><td>${d.vehicle?.plateNo || ""}</td><td>${statusBadge(d.status)}</td></tr>`).join("")}</tbody></table>
        </div>`;
    document.getElementById("dispatchForm").addEventListener("submit", async e => {
        e.preventDefault();
        const data = Object.fromEntries(new FormData(e.target));
        data.orderId = Number(data.orderId);
        data.driverId = Number(data.driverId);
        data.vehicleId = Number(data.vehicleId);
        await api("/api/dispatches", { method: "POST", body: JSON.stringify(data) });
        loadPage("dispatches");
    });
}

async function simpleList(page, endpoint, columns, formHtml, onSubmit) {
    const data = await api(endpoint);
    content.innerHTML = `<div class="card">
        <div class="section-title"><h3>${page}</h3><span class="pill">Live Data</span></div>
        ${formHtml || ""}
        <table><thead><tr>${columns.map(c => `<th>${c.label}</th>`).join("")}</tr></thead>
        <tbody>${data.map(row => `<tr>${columns.map(c => `<td>${c.render ? c.render(row) : (row[c.key] ?? "")}</td>`).join("")}</tr>`).join("")}</tbody></table>
    </div>`;
    if (onSubmit) onSubmit();
}

async function loadDrivers() {
    await simpleList("Drivers", "/api/drivers", [
        {label:"ID", render:r=>"#"+r.id}, {label:"Name", key:"name"}, {label:"License", key:"licenseNo"}, {label:"Phone", key:"phone"}, {label:"Active", render:r=>r.active ? "Yes" : "No"}
    ], `<form class="form" id="driverForm">
            <input name="name" placeholder="Driver Name" required />
            <input name="licenseNo" placeholder="License No" />
            <input name="phone" placeholder="Phone" />
            <button class="primary-btn" type="submit">Add Driver</button>
        </form>`, () => {
        document.getElementById("driverForm").addEventListener("submit", async e => {
            e.preventDefault();
            await api("/api/drivers", { method:"POST", body: JSON.stringify(Object.fromEntries(new FormData(e.target))) });
            loadPage("drivers");
        });
    });
}

async function loadVehicles() {
    await simpleList("Vehicles", "/api/vehicles", [
        {label:"ID", render:r=>"#"+r.id}, {label:"Plate", key:"plateNo"}, {label:"Type", key:"type"}, {label:"Capacity", key:"capacity"}, {label:"Active", render:r=>r.active ? "Yes" : "No"}
    ], `<form class="form" id="vehicleForm">
            <input name="plateNo" placeholder="Plate No" required />
            <input name="type" placeholder="Vehicle Type" />
            <input name="capacity" placeholder="Capacity" />
            <button class="primary-btn" type="submit">Add Vehicle</button>
        </form>`, () => {
        document.getElementById("vehicleForm").addEventListener("submit", async e => {
            e.preventDefault();
            await api("/api/vehicles", { method:"POST", body: JSON.stringify(Object.fromEntries(new FormData(e.target))) });
            loadPage("vehicles");
        });
    });
}

async function loadDocuments() {
    const orders = await api("/api/orders");
    const docs = await api("/api/documents");
    content.innerHTML = `<div class="card">
        <div class="section-title"><h3>Documents</h3><span class="pill">Document Tracking</span></div>
        <form class="form" id="docForm">
            <select name="orderId"><option value="">Related Order</option>${orders.map(o => `<option value="${o.id}">#${o.id} - ${o.customer?.companyName || ""}</option>`).join("")}</select>
            <input name="fileName" placeholder="File Name" required />
            <input name="documentType" placeholder="Document Type" />
            <input name="storagePath" placeholder="Storage Path" />
            <button class="primary-btn" type="submit">Add Document Record</button>
        </form>
        <table><thead><tr><th>ID</th><th>Order</th><th>File</th><th>Type</th><th>Uploaded</th></tr></thead>
        <tbody>${docs.map(d => `<tr><td>#${d.id}</td><td>${d.order ? "#"+d.order.id : ""}</td><td>${d.fileName || ""}</td><td>${d.documentType || ""}</td><td>${(d.uploadedAt || "").replace("T"," ").slice(0,16)}</td></tr>`).join("")}</tbody></table>
    </div>`;
    document.getElementById("docForm").addEventListener("submit", async e => {
        e.preventDefault();
        const data = Object.fromEntries(new FormData(e.target));
        if (data.orderId) data.orderId = Number(data.orderId); else data.orderId = null;
        await api("/api/documents", { method:"POST", body: JSON.stringify(data) });
        loadPage("documents");
    });
}

async function loadPage(page) {
    pageTitle.textContent = page.charAt(0).toUpperCase() + page.slice(1);
    try {
        if (page === "dashboard") return await loadDashboard();
        if (page === "customers") return await loadCustomers();
        if (page === "orders") return await loadOrders();
        if (page === "dispatches") return await loadDispatches();
        if (page === "drivers") return await loadDrivers();
        if (page === "vehicles") return await loadVehicles();
        if (page === "documents") return await loadDocuments();
    } catch (e) {
        content.innerHTML = `<div class="card"><h3>Error</h3><p>${e.message}</p></div>`;
    }
}

loadPage("dashboard");
