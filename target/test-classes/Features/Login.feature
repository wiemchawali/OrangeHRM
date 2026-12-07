Feature:   OrangeHRM LOGINPAGE

Scenario:  login with valid credentials

Given admin is on login page

When admin enter correct username "Admin" et correct password "admin123"

Then admin directed to the homepage that contains "Dashboard"


Scenario:  login with invalid credentials

Given admin is on login page

When admin enter incorrect username "wiem" et incorrect password "wiem123"

Then admin is still on login page that contains message "Invalid credentials"
