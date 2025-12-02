# HSGASEngine

Implementação em Java de uma Engine simples para simulação do movimento de partículas. 

# Estrutura do projeto:

```
src/main/java
├── com/hsgas/engine
│   ├── Main.java              # Classe principal para iniciar o programa
│   │
│   ├── controller             # O Controller (Gerencia o ciclo e a entrada)
│   │   ├── MainLoop.java      # O loop principal da simulação
│   │   └── InputHandler.java  # Lida com o mouse/teclado para View e Model
│   │
│   ├── model                  # O Model (Toda a lógica de física e estado)
│   │   ├── system             # O Núcleo do Motor de Física
│   │   │   └── PhysicsEngine.java  # Gerencia a simulação, o tempo (Δt) e os objetos
│   │   │
│   │   ├── entity             # Partículas e Objetos Físicos
│   │   │   └── Particle.java
│   │   │   └── Body.java      # Se você adicionar corpos rígidos mais tarde
│   │   │
│   │   └── math               # Sua biblioteca de matemática personalizada
│   │       └── Vector3D.java
│   │       └── Matrix4x4.java # (Para transformações 3D na View)
│   │
│   └── view                   # A View (Renderização e Interface Gráfica)
│       ├── renderer           # Classes que interagem com o OpenGL
│       │   └── Renderer3D.java
│       │   └── Camera.java
│       │
│       └── components         # Qualquer UI extra (botões, painéis,HUD)
│           └── UIElement.java
```

--- 

## 🏗️ Estrutura do Projeto e Arquitetura

A arquitetura mais sensata para separar a lógica de física da visualização é o padrão Model-View-Controller (MVC) ou, de forma mais moderna para engines, o Entity-Component-System (ECS) simplificado.

| Componente | Função | Classes Principais |
| -------- | ----- | ----------- |
| Model (Lógica)  | Contém toda a lógica de física, estado das partículas e o PhysicsEngine. É completamente independente da interface gráfica.     | Vector3D, Particle, PhysicsEngine     |
| View (Gráfica)  | Responsável apenas por renderizar o estado atual do Model (posições, cores, etc.) e a câmera 3D.     | Renderer3D (Usando JOGL), Camera  |
| Controller (Entrada)   | Lida com entradas do usuário (teclado, mouse) e as traduz em comandos para o Model (ex: iniciar simulação, mudar Δt) ou para a View (ex: mover a câmera). | InputHandler |

# Bibliotecas Utilizadas

### Gráficos

LibGDX ou JavaFX

# Métodos de Cálculo

O método Velocity Verlet é a melhor escolha, pois é um integrador simpático de segunda ordem (ordem de precisão $O(\Delta t^2)$) que conserva a energia total do sistema em interações conservativas (como a gravidade) ao longo de longos períodos de tempo. Isso é crucial para simulações de trajetória e órbitas.