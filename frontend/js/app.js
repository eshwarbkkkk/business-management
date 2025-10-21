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