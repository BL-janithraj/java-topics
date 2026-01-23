/**************** UC 2 – On Document Load ****************/
window.addEventListener("DOMContentLoaded", () => {

    const salary = document.querySelector("#salary");
    const salaryOutput = document.querySelector("#salaryOutput");

    // Default salary display
    salaryOutput.textContent = salary.value;

    // Salary range listener
    salary.addEventListener("input", () => {
        salaryOutput.textContent = salary.value;
    });
});


/**************** UC 1 – Employee Payroll Class ****************/
class EmployeePayroll {

    constructor() {}

    get name() { return this._name; }
    set name(name) {
        let nameRegex = /^[A-Z][a-z]{2,}$/;
        if (!nameRegex.test(name))
            throw "Name is Invalid (First letter capital, min 3 chars)";
        this._name = name;
    }

    get profilePic() { return this._profilePic; }
    set profilePic(pic) { this._profilePic = pic; }

    get gender() { return this._gender; }
    set gender(gender) { this._gender = gender; }

    get department() { return this._department; }
    set department(dept) { this._department = dept; }

    get salary() { return this._salary; }
    set salary(salary) { this._salary = salary; }

    get startDate() { return this._startDate; }
    set startDate(date) {
        let today = new Date();
        let start = new Date(date);
        if (start > today)
            throw "Start Date cannot be future date";
        this._startDate = date;
    }

    get notes() { return this._notes; }
    set notes(notes) { this._notes = notes; }
}


/**************** UC 3 – Create Employee Payroll Object On Save ****************/
function saveEmployee(event) {
    event.preventDefault();

    let emp = new EmployeePayroll();

    // Name Validation
    try {
        emp.name = document.querySelector("#name").value;
        document.querySelector("#nameError").textContent = "";
    } catch (e) {
        document.querySelector("#nameError").textContent = e;
        return;
    }

    // Date Validation
    try {
        emp.startDate = document.querySelector("#startDate").value;
        document.querySelector("#dateError").textContent = "";
    } catch (e) {
        document.querySelector("#dateError").textContent = e;
        return;
    }

    // Other Fields
    emp.profilePic = document.querySelector("input[name='profile']:checked").value;
    emp.gender = document.querySelector("input[name='gender']:checked").value;
    emp.salary = document.querySelector("#salary").value;
    emp.notes = document.querySelector("#notes").value;

    // Department (Multiple)
    let deptArr = [];
    document.querySelectorAll("input[type='checkbox']:checked")
        .forEach(cb => deptArr.push(cb.value));
    emp.department = deptArr;

    saveToLocalStorage(emp);
}


/**************** UC 4 – Save to Local Storage ****************/
function saveToLocalStorage(emp) {

    let empList = JSON.parse(localStorage.getItem("EmployeePayrollList")) || [];
    empList.push(emp);

    localStorage.setItem("EmployeePayrollList", JSON.stringify(empList));

    alert("Employee Payroll Saved Successfully!");
    resetForm();
}


/**************** UC 5 – Reset Form ****************/
function resetForm() {
    document.getElementById("empForm").reset();
    document.querySelector("#salaryOutput").textContent = "10000";
    document.querySelector("#nameError").textContent = "";
    document.querySelector("#dateError").textContent = "";
}
