let tasks = [];

const taskInput   = document.getElementById("taskInput");
const addBtn      = document.getElementById("addBtn");
const searchInput = document.getElementById("searchInput");
const taskList    = document.getElementById("taskList");

function taskRender() {
  taskList.innerHTML = "";
  const searchFilter = searchInput.value.toLowerCase();

  tasks.forEach((task, index) => {
    if (!task.text.toLowerCase().includes(searchFilter)) return;

    const li = document.createElement("li");

    const checkbox = document.createElement("input");
    checkbox.type = "checkbox";
    checkbox.checked = task.done;
    checkbox.addEventListener("change", () => {
      tasks[index].done = checkbox.checked;
      save();
      taskRender();
    });

    const span = document.createElement("span");
    span.textContent = task.text;

    const delBtn = document.createElement("button");
    delBtn.textContent = "Delete";
    delBtn.addEventListener("click", () => {
      tasks.splice(index, 1);
      save();
      taskRender();
    });

    li.append(checkbox, span, delBtn);
    taskList.appendChild(li);
  });
}

addBtn.addEventListener("click", () => {
  const text = taskInput.value.trim();
  if (text === "") return;

  tasks.push({ text: text, done: false });
  taskInput.value = "";

  save();
  taskRender();
});

searchInput.addEventListener("input", taskRender);

function save() {
  localStorage.setItem("tasks", JSON.stringify(tasks));
}

function load() {
  const saved = localStorage.getItem("tasks");
  if (saved) tasks = JSON.parse(saved);
}

load();
taskRender();