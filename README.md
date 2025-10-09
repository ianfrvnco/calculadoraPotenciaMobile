
# ⚡ Calculadora Potência Mobile

Um aplicativo Android simples desenvolvido em Java + XML no Android Studio, com foco em calcular o consumo de energia com base na potência do aparelho e tempo de uso.  
Projeto criado como parte dos estudos de desenvolvimento mobile nativo e lógica matemática aplicada.

---

## 🧠 Sobre o Projeto

A Calculadora Potência Mobile tem como objetivo:

- Praticar lógica matemática com base em valores numéricos
- Criar uma interface funcional com campos de entrada
- Exibir resultados de forma clara e objetiva
- Trabalhar com validação de dados e interação com o usuário

---

## 🛠️ Tecnologias Utilizadas

| Categoria         | Ferramenta         |
|------------------|--------------------|
| IDE              | Android Studio     |
| Linguagem        | Java               |
| Layouts          | XML                |
| Versão mínima    | API 26 (Android 8.0 Oreo) |
| Estrutura de UI  | ConstraintLayout / LinearLayout |
| Componentes      | EditText, Button, TextView |

---

## 📱 Estrutura do Projeto

```
app/ 
├── java/ 
│ └── br/ulbra/calculadorapotencia/ 
│   └── MainActivity.java 
├── res/ 
│    ├── layout/ 
│    │      └── activity_main.xml 
│    └── values/ 
│          └── strings.xml 
└── AndroidManifest.xml
```

---

## 🧩 Lógica de Funcionamento

A classe `MainActivity` realiza o seguinte fluxo:

1. O usuário insere a potência (em watts) e o tempo de uso (em horas).
2. Ao clicar no botão, o app calcula o consumo de energia em kWh.
3. O resultado é exibido na tela com uma recomendação.

```java
double consumo = (potencia * tempo) / 1000;
txtResultado.setText("Consumo: " + consumo + " kWh");

---

🧰 Estrutura XML
O layout principal (activity_main.xml) contém:

2 EditText para entrada de potência e tempo

1 Button para calcular

1 TextView para exibir o resultado

Exemplo de uso do atributo onClick:

<Button
    android:id="@+id/btnCalcular"
    android:onClick="calcularConsumo"
    android:text="Calcular"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"/>

---

✅ Funcionalidades Implementadas
Entrada de potência e tempo de uso

Cálculo do consumo em kWh

Exibição do resultado na tela

Validação básica de campos vazios

---

🎯 Desafios Extras (para estudo)
🔹 Desafio 1 – Custo de energia Permita que o usuário insira o valor do kWh e calcule o custo total.

🔹 Desafio 2 – Histórico de cálculos Armazene os últimos resultados para consulta.

🔹 Desafio 3 – Interface aprimorada Adicione ícones, cores e fontes personalizadas para melhorar a usabilidade.

---

👨‍💻 Autor / Equipe
Nome: Ian Franco

Instituição: São Lucas – Curso Técnico em Informática

Disciplina: Desenvolvimento Mobile Android

Professor: Jeferson Leon

---

📚 Licença
Este projeto foi desenvolvido para fins educacionais. Você pode modificar, reutilizar e distribuir livremente o código, mantendo os devidos créditos.
