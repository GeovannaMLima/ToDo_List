import { useState, useEffect } from 'react'
import './style.css'
import { Button,Form, InputGroup,ListGroup, Row, Col } from 'react-bootstrap'   
import { TrashFill, PencilFill, StarFill } from 'react-bootstrap-icons'
import api from '../../services/api'
import Snowfall from 'react-snowfall'

function ToDo() {
  //tarefa
  const [tasks, setTasks] = useState([]);
  const [inputText, setInputText] = useState('');
  const [editingId, setEditingId] = useState(null);//editar

  
  useEffect(() => {
    carregarTarefas();
  }, []);

  async function carregarTarefas() {
    try {
        const response = await api.get('/toDo'); 
        setTasks(response.data);
    } catch (error) {
        console.error("Erro ao buscar tarefas", error);
    }
  }

  //form
  function handleChange(e) {
    setInputText(e.target.value);
  }

  //salva e att lista
  async function handleSave(e) {
    e.preventDefault();
    
    if (!inputText) return; 

    try {
      if (editingId) {
        await api.put(`/toDo/${editingId}`, { text: inputText });
        setEditingId(null); 
      } else {
        await api.post('/toDo', { text: inputText, concluido: false });
      }
      setInputText(''); 
      carregarTarefas(); 
    } catch (error) {
      console.error(error);
    }
  }

  //deleta e att lista
  async function handleDelete(id) {
    try {
        await api.delete(`/toDo/${id}`);
        carregarTarefas(); 
    } catch (error) {
        console.error("Erro ao deletar", error);
    }
  }

  //edita
  function handleEdit(task) {//botao
    setInputText(task.text);
    setEditingId(task.id);
  }

  // checboox
  async function handleToggle(task) {
    try {
        // Envia o contrário do status atual
        await api.put(`/toDo/${task.id}`, { ...task, concluido: !task.concluido });
        carregarTarefas();
    } catch (error) {
        console.error(error);
    }
  }

  return (
    <div className="main-container" style={{ position: 'relative' }}>

      <Snowfall 
         color="white" 
         snowflakeCount={200} 
         style={{
            position: 'fixed',
            width: '100vw',
            height: '100vh',
            zIndex: 1 
         }}
      />

      <div className="content-container"style={{ position: 'relative', zIndex: 2 }}>
        
        <h1 className="title">ToDo List</h1>

        <Form onSubmit={handleSave}>
          <Form.Label className="input-label">Tarefa</Form.Label>
          
          <div className="custom-input-group">
            <Form.Control
              type="text"
              value={inputText}
              onChange={handleChange}
              className="custom-input"
            />
            <Button type="submit" className="custom-button-add">
              <span className="plus-icon">+</span>
            </Button>
          </div>
        </Form>

        <div className="star-container">
          <StarFill className="gold-star" />
        </div>

        <div className="list-container">
          {tasks.map((task) => (
            <div key={task.id} className="task-item">
              <div className="d-flex align-items-center flex-grow-1">
                <input 
                    type="checkbox" 
                    className="custom-checkbox"
                    checked={task.concluido}
                    onChange={() => handleToggle(task)}
                />
                <span className={`task-text ${task.concluido ? 'completed' : ''}`}>
                  {task.text}
                </span>
              </div>
              <div className="action-buttons">
                <PencilFill className="icon-edit" onClick={() => handleEdit(task)} />
                <TrashFill className="icon-delete" onClick={() => handleDelete(task.id)} />
              </div>
            </div>
          ))}
        </div>

      </div>
    </div>
  )
  
}

export default ToDo
