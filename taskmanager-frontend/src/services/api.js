const API_URL = "http://localhost:8080"

export async function getTarefas(){
    const resp = await fetch(`${API_URL}/tarefas`);
    return resp.json();
}

export async function createTarefa(t){
    const resp = await fetch(`${API_URL}/tarefas`,{
        method:"POST",
        headers:{"Content-Type": "application/json"},
        body: JSON.stringify(t),
    });
    return resp.json();
}