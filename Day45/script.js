/*************************************************
 * Employee Payroll Home Page – script.js
 * Covers UC 3, UC 4, UC 5, UC 6
 *************************************************/

/**************** Global Variable (UC 6) ****************/
let empPayrollList = [];


/**************** UC 6 – Load From Local Storage ****************/
window.addEventListener("DOMContentLoaded", () => {

    empPayrollList = JSON.parse(localStorage.getItem("EmployeePayrollList")) || [];

    // Display Employee Count in Header
    document.querySelector("#empCount").textContent = empPayrollList.length;

    // Display Table Data
    displayEmployeePayrollData();
});


/**************** UC 3 & UC 4 – Display Table Using Template Literals ****************/
function displayEmployeePayrollData() {

    let tableHeader = `
        <tr>
            <th>Profile</th>
            <th>Name</th>
            <th>Gender</th>
            <th>Department</th>
            <th>Salary</th>
            <th>Start Date</th>
            <th>Actions</th>
        </tr>
    `;

    let tableBody = "";

    empPayrollList.forEach(emp => {
        tableBody += `
            <tr>
                <td>
                    <img src="${emp._profilePic}" width="40">
                </td>
                <td>${emp._name}</td>
                <td>${emp._gender}</td>
                <td>${getDepartmentHtml(emp._department)}</td>
                <td>₹${emp._salary}</td>
                <td>${emp._startDate}</td>
                <td>
                    <span style="cursor:pointer">🗑️</span>
                    <span style="cursor:pointer">✏️</span>
                </td>
            </tr>
        `;
    });

    document.querySelector("#displayTable").innerHTML = tableHeader + tableBody;
}


/**************** UC 5 – Display Department Using for loop ****************/
function getDepartmentHtml(deptList) {

    let deptHtml = "";
   
    console.log(a);
    let a = 0;


    for (let dept of deptList) {
        deptHtml += `<span class="dept">${dept}</span>`;
    }

    return deptHtml;
}
