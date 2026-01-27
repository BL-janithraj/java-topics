function getEmployees() {
  httpService.get()
    .then(data => {
      document.getElementById("output").innerText =
        JSON.stringify(data, null, 2);
    })
    .catch(err => console.error(err));
}
function addEmployee() {
  const employee = {
    name: "Alice",
    salary: 60000,
    gender: "F",
    startDate: "2024-02-01"
  };

  httpService.post(employee)
    .then(data => alert("Employee Added"))
    .catch(err => console.error(err));
}

function updateEmployee() {
  const updatedEmployee = {
    id: 1,
    name: "John Updated",
    salary: 70000,
    gender: "M",
    startDate: "2024-01-10"
  };

  httpService.put(1, updatedEmployee)
    .then(() => alert("Employee Updated"))
    .catch(err => console.error(err));
}

function deleteEmployee() {
  httpService.delete(1)
    .then(() => alert("Employee Deleted"))
    .catch(err => console.error(err));
}
