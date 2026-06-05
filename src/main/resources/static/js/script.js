
const API= "/api/tasks";
const el =(id) => document.getElementById(id);
const taskForm= el("taskForm");
const taskId= el("taskId");
const title = el("title");
const description= el("description");
const status = el("status");
const priority= el("priority");
const dueDate =el("dueDate");
const msg= el("msg");
const formTitle=el("formTitle");
const saveBtn= el("saveBtn");
const cancelBtn =el("cancelBtn");
const searchQ = el("searchQ");
const filterStatus = el("filterStatus");
const filterPriority = el("filterPriority");
const refreshBtn = el("refreshBtn");
const tasksList = el("tasksList");

function setMessage(text = "") {
    msg.textContent = text;
}

function resetForm() {
    taskId.value = "";
    title.value = "";
    description.value = "";
    status.value = "TODO";
    priority.value = "MEDIUM";
    dueDate.value = "";
    formTitle.textContent = "Add Task";
    saveBtn.textContent = "Save";
    setMessage("");
}


function buildQuery() {
    const params = new URLSearchParams();
    if (searchQ.value.trim()) params.set("q", searchQ.value.trim());
    if (filterStatus.value) params.set("status", filterStatus.value);
    if (filterPriority.value) params.set("priority", filterPriority.value);
    const qs = params.toString();
    return qs ? `?${qs}` : "";
}


async function loadTasks() {
    tasksList.innerHTML = "Loading...";
    setMessage("");
    try {
        const res = await fetch(API + buildQuery());
        const data = await res.json();
        tasksList.innerHTML = "";
        if (!data.length) {
            tasksList.innerHTML = "<div class='small'>No tasks found.</div>";
            return;
        }
        data.forEach(renderTask);
    } catch (e) {
        tasksList.innerHTML = "";
        setMessage("Failed to load tasks.");
    }
}

function renderTask(t) {
    const div = document.createElement("div");
    div.className = "item";

    const due = t.dueDate ? `Due: ${t.dueDate}` : "No due date";

    div.innerHTML = `
    <div class="top">
      <strong>${escapeHtml(t.title)}</strong>
      <div class="rowBtns">
        <button class="secondary" data-action="edit">Edit</button>
        <button class="secondary" data-action="delete">Delete</button>
      </div>
    </div>
    <div class="small">${escapeHtml(t.description || "")}</div>
    <div>
      <span class="badge">Status: ${t.status}</span>
      <span class="badge">Priority: ${t.priority}</span>
      <span class="badge">${due}</span>
    </div>
  `;

    div.querySelector('[data-action="edit"]').addEventListener("click", () => fillForm(t));
    div.querySelector('[data-action="delete"]').addEventListener("click", () => deleteTask(t.id));
    tasksList.appendChild(div);
}

function fillForm(t) {
    taskId.value = t.id;
    title.value = t.title || "";
    description.value = t.description || "";
    status.value = t.status || "TODO";
    priority.value = t.priority || "MEDIUM";
    dueDate.value = t.dueDate || "";

    formTitle.textContent = "Edit Task";
    saveBtn.textContent = "Update";
    setMessage("");
    window.scrollTo({ top: 0, behavior: "smooth" });
}


async function saveTask(payload) {
    const isEdit = !!taskId.value;
    const url = isEdit ? `${API}/${taskId.value}` : API;
    const method = isEdit ? "PUT" : "POST";

    const res = await fetch(url, {
        method,
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(payload),
    });

    const data = await res.json().catch(() => null);
    if (!res.ok) {
        const err = data?.error||"Request failed";
        throw new Error(err);
    }
}


async function deleteTask(id) {
    if (!confirm("Delete this task?")) return;
    const res = await fetch(`${API}/${id}`, { method: "DELETE" });
     if (!res.ok) {
        setMessage("Failed to delete task.");
        return;
    }
    await loadTasks();
 }

taskForm.addEventListener("submit", async (e) => {
    e.preventDefault();
    setMessage("");

    const payload = {
        title: title.value.trim(),
        description: description.value.trim(),
        status: status.value,
        priority: priority.value,
        dueDate: dueDate.value ? dueDate.value : null,
    };
    try {
        await saveTask(payload);
        resetForm();
        await loadTasks();
    } catch (err) {
        setMessage(err.message);
    }
});

cancelBtn.addEventListener("click", resetForm);
refreshBtn.addEventListener("click", loadTasks);

[searchQ, filterStatus, filterPriority].forEach((x) =>
    x.addEventListener("input", () => loadTasks())
);


function escapeHtml(str) {
    return String(str).replace(/[&<>"']/g, (m) => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#039;",
    }[m]));
}
resetForm();
loadTasks();
