async function testBackendConnection(){
    try{
        const response = await fetch("http://localhost:8080/api/health");
        if(response.ok){
            const data=await response.text();
            console.log("Backend connection successful:", data);
            document.getElementById("status").innerText="Backend Connected Successfully";

        }else{
            document.getElementById("status").innerText="Backend Connection Failed";
        }
    }catch(error){
        console.error("Error connecting to backend:",error);
        document.getElementById("status").innerText="Backend Connection Error";
    }
}
window.onload=testBackendConnection;

function validateSignUp(){
    const name=document.getElementById("name").value.trim();
    const email=document.getElementById("email").value.trim();
    const password=document.getElementById("password").value.trim();

    if(!name || !email || !password){
        alert("⚠️ Please fill in all fields before submitting!");
        return false;
    }

    const emailPattern = /^[^ ]+@[^ ]+\.[a-z]{2,3}$/;
    if(!email.match(emailPattern)){
        alert("📧 Please enter a valid email addresss!");
        return false;
    }

    if(password.length<6){
        alert("🔒 Password must be at least 6 characters long");
        return false;
    }

    alert("✅ Form validated successfully!");
    return true;
}

document.getElementById("signupForm").addEventListener("submit",function(event){
    event.preventDefault();
    if(!validateSignUp()){
        return;
    }

    fetch("http://localhost:8080/api/users/signup",{
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            name: document.getElementById("name").value,
            email:document.getElementById("email").value,
            password:document.getElementById("password").value
        })
    })
    .then(response => response.text())
    .then(data => alert("🎉"+data))
    .catch(error => console.error("Error:",error));
});

function validateLogin(){
    const email= document.getElementById("loginEmail").value.trim();
    const password = document.getElementById("loginPassword").value.trim();

    if(!email || !password){
        alert("⚠️ Please enter both email and password!");
        return false;
    }

    const emailPattern  = /^[^ ]+@[^ ]+\.[a-z]{2,3}$/;
    if(!email.match(emailPattern)){
        alert("Please enter a valid email address!");
        return false;
    }

    if(password.length <6){
        alert("Password must be at least 6 characters long!");
        return false;
    }

    return true;
}

document.getElementById("loginForm").addEventListener("submit",function(event){
    event.preventDefault();
    if(!validateLogin()){
        return;
    }
    
    fetch("http://localhost:8080/api/users/login",{
        method:"POST",
        headers:{"Content-Type": "application/json"},
        body: JSON.stringify({
            email:document.getElementById("loginEmail").value,
            password: document.getElementById("loginPassword").value
        })
    })
    .then(response => {
        if(!response.ok){
            throw new Error("Invalid credentials");
        }
        return response.json();
    })
    .then(data => {
        alert("Login successful!");
        console.log(data);
        window.location.href="dashboard.html";
    })
    .catch(error =>{
        console.error("Error:",error);
        alert("Login failed. Please check your credentials.");
    });
})