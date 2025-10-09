🎯 Objetivo do Projeto
O app Calculadora Potência Mobile tem como finalidade:

Praticar a criação de interfaces com campos de entrada e botões

Aplicar lógica matemática para cálculo de potência (base^expoente)

Exibir resultados dinamicamente na tela

Trabalhar com tratamento de erros e validações básicas

🛠️ Tecnologias Utilizadas
Categoria	Ferramenta
IDE	Android Studio
Linguagem	Java
Layouts	XML
Versão mínima Android	API 26 (Android 8.0 Oreo)
Estrutura de UI	LinearLayout / ConstraintLayout
Componentes	EditText, Button, TextView
📱 Estrutura do Projeto
Código
app/
 ├── java/
 │    └── br/ulbra/calculadorapotencia/
 │         └── MainActivity.java
 ├── res/
 │    ├── layout/
 │    │     └── activity_main.xml
 │    └── values/
 │          └── strings.xml
 └── AndroidManifest.xml
🧩 Lógica de Funcionamento
A classe MainActivity realiza o seguinte fluxo:

O usuário insere a base e o expoente nos campos de texto.

Ao clicar no botão, o app calcula a potência usando Math.pow(base, expoente).

O resultado é exibido em um TextView.

java
double resultado = Math.pow(base, expoente);
txtResultado.setText("Resultado: " + resultado);
🧰 Estrutura XML
O layout principal (activity_main.xml) contém:

2 EditText (base e expoente)

1 Button para calcular

1 TextView para exibir o resultado

Exemplo de uso do atributo onClick:

xml
<Button
    android:id="@+id/btnCalcular"
    android:onClick="calcularPotencia"
    android:text="Calcular"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"/>
✅ Funcionalidades Implementadas
Entrada de base e expoente

Cálculo da potência

Exibição do resultado

Validação básica de campos vazios

🎯 Desafios Extras (para estudo)
🔹 Desafio 1 – Validação avançada Evite que o usuário insira letras ou símbolos inválidos.

🔹 Desafio 2 – Histórico de cálculos Implemente uma lista que armazene os últimos resultados.

🔹 Desafio 3 – Interface aprimorada Adicione ícones, cores e fontes personalizadas para melhorar a usabilidade.

👨‍💻 Autor / Equipe
Nome: Ian Franco Instituição: São Lucas – Curso Técnico em Informática Disciplina: Desenvolvimento Mobile Android Professor: Jeferson Leon

📚 Licença
Este projeto foi desenvolvido para fins educacionais. Você pode modificar, reutilizar e distribuir livremente o código, mantendo os devidos créditos.

🚀 Let's Code!
"A melhor forma de aprender é construindo. Então... bora codar!"
