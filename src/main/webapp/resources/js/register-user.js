function validateRegister(event) {
    var firstNameElement = document.getElementById("firstName");
    var lastNameElement = document.getElementById("lastName");
    var emailElement = document.getElementById("email");
    var userNameElement = document.getElementById("userName");
    var passwordElement = document.getElementById("password");
    var confirmPasswordElement = document.getElementById("confirmPassword");

    var status = true;
    var message = "";
    if (firstNameElement.value === "") {
        setBorderColor(firstNameElement, true);
        message = "Please fill all mandatory fields";
        status = false;
    } else {
        setBorderColor(firstNameElement, false);
    }
    if (lastNameElement.value === "") {
        setBorderColor(lastNameElement, true);
        message = "Please fill all mandatory fields";
        status = false;
    } else {
        setBorderColor(lastNameElement, false);
    }
    if (emailElement.value === "") {
        setBorderColor(emailElement, true);
        message = "Please fill all mandatory fields";
        status = false;
    } else if (!validateEmail(emailElement.value)) {
        setBorderColor(emailElement, true);
        message = "Email is incorrect format";
        status = false;
    } else {
        setBorderColor(emailElement, false);
    }
    if (userNameElement.value === "") {
        setBorderColor(userNameElement, true);
        message = "Please fill all mandatory fields";
        status = false;
    } else {
        setBorderColor(userNameElement, false);
    }
    if (passwordElement.value === "") {
        setBorderColor(passwordElement, true);
        message = "Please fill all mandatory fields";
        status = false;
    } else {
        setBorderColor(passwordElement, false);
    }
    if (confirmPasswordElement.value === "") {
        setBorderColor(confirmPasswordElement, true);
        message = "Please fill all mandatory fields";
        status = false;
    } else if (passwordElement.value !== confirmPasswordElement.value) {
        setBorderColor(confirmPasswordElement, true);
        message = "Confirm password is not match with password";
        status = false;
    } else {
        setBorderColor(confirmPasswordElement, false);
    }
    document.getElementById("error").innerHTML = message;
    if (!status) {
        event.preventDefault();
    } else {
        setBorderColor(firstNameElement, false);
        setBorderColor(lastNameElement, false);
        setBorderColor(emailElement, false);
        setBorderColor(userNameElement, false);
        setBorderColor(passwordElement, false);
        setBorderColor(confirmPasswordElement, false);
        showUserRegisted();
    }
    return status;
}

function showUserRegisted() {
    var table = document.getElementById("tbl-result").getElementsByTagName("tbody")[0];
    var index = table.rows.length;
    if (table.rows.length === 0) {
        var thead = document.getElementById("tbl-result").getElementsByTagName("thead")[0];
        var row = thead.insertRow(0);
        row.insertCell(0).outerHTML = "<th>No</th>";
        row.insertCell(1).outerHTML = "<th>First Name</th>";
        row.insertCell(2).outerHTML = "<th>Last Name</th>";
        row.insertCell(3).outerHTML = "<th>Email</th>";
        row.insertCell(4).outerHTML = "<th>Username</th>";
    }
    var row = table.insertRow(table.rows.length);
    row.insertCell(0).innerHTML = ++index;
    row.insertCell(1).innerHTML = document.getElementById("firstName").value;
    row.insertCell(2).innerHTML = document.getElementById("lastName").value;
    row.insertCell(3).innerHTML = document.getElementById("email").value;
    row.insertCell(4).innerHTML = document.getElementById("userName").value;
}

function validateEmail(email) {
    var re = /^(([^<>()[\]\\.,;:\s@\"]+(\.[^<>()[\]\\.,;:\s@\"]+)*)|(\".+\"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
    return re.test(email);
}

function setBorderColor(element, isInvalid) {
    if (isInvalid) {
        element.style.borderColor = "red";
    } else if (element.value !== "") {
        element.style.borderColor = "green";
    }
}

// Highlight khi load lại trang nếu đăng ký thành công
window.onload = function () {
    var message = document.getElementById("error").innerHTML.trim();
    if (message === "User registered successfully!") {
        var firstNameElement = document.getElementById("firstName");
        var lastNameElement = document.getElementById("lastName");
        var emailElement = document.getElementById("email");
        var userNameElement = document.getElementById("userName");
        var passwordElement = document.getElementById("password");
        var confirmPasswordElement = document.getElementById("confirmPassword");

        if (firstNameElement.value !== "") setBorderColor(firstNameElement, false);
        if (lastNameElement.value !== "") setBorderColor(lastNameElement, false);
        if (emailElement.value !== "" && validateEmail(emailElement.value)) setBorderColor(emailElement, false);
        if (userNameElement.value !== "") setBorderColor(userNameElement, false);
        if (passwordElement.value !== "") setBorderColor(passwordElement, false);
        if (confirmPasswordElement.value !== "" && confirmPasswordElement.value === passwordElement.value) {
            setBorderColor(confirmPasswordElement, false);
        }
    }
};
