import { useEffect, useState } from "react";
import {getTarefas, createTarefa} from "./services/api.js";

function App() {

    const [lista, setLista] = useState([]);
    const [titulo, setTitulo] = useState("");

    useEffect(() =>{
        carregar();
    },[]);

    async function carregar(){
        const dados = await getTarefas();
        setLista(dados);
    }

    async function salvar(){
        await createTarefa({titulo: titulo});
        setTitulo("");
        carregar();
    }
    return (
        <div className="min-h-screen flex items-center bg-gray-100 p-6">
            <div className="bg-white rounded-2xl shadow-xl p-8 max-w-md w-full text-center">
                <h1 className="text-4xl font-bold text-gray-900 mb-4">
                Gerenciador de Tarefas
                </h1>

                <p className="text-gray-600 text-lg">
                    Bem-Vindo! em breve está sera a interface do seu sistema
                </p>
                <input
                    type="text"
                    className="w-full border rounded-xl py-2 px-3 mb-4"
                    placeholder="Título da tarefa"
                    value={titulo}
                    onChange={e => setTitulo(e.target.value)}
                />



            <button className="mt-6 w-full bg-blue-600 hover:bg-blue-700 text-white py-3 rounded-xl font-semibold text-lg transition"
                onClick={salvar}
                disabled={titulo.trim() === ""}
            >
                Criar uma nova tarefa
            </button>
            </div>
        </div>
    )

}

export default App;