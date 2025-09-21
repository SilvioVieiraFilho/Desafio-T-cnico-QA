Feature:Validação do registro

  Scenario: Validação do campo Country obrigatório no cadastro de usuário
    Given que o navegador está aberto
    And o usuário acessa a URL "https://demo.automationtesting.in/"
    And clique no botão "btn2"
    And o usuário envia a imagem "C:/Users/nino_/Pictures/Bandeira da india.png"
    And o usuario  preenche o campo First Name
    And o usuario preenche o campo Last Name
    And o usuario preenche o campo adress
    And o usuario preenche o campo e-mail
    And o usuario preenche o campo phone
    And clique no button Male
    And clique na checkbox Movie "checkbox2"
    And o usuário seleciona o idioma English
    And o usuário seleciona a skill "Python"
    And o usuario NÃO seleciona nenhum country
    And o usuario seleciona o country "India"
    And o usuario seleciona o years Date of birth "2000"
    And o usuario seleciona o mounth Date of birth "April"
    And o usuario seleciona o day Date of birth "20"
    And o usuario preenche o campo password "12345"
    And o usuario preenche o campo ConfirmPassword "12345"
    When o usuario clicar no botao submit "submitbtn"
    Then o usuario recebera uma mensagem de campo obrigatorio

  Scenario: Upload de arquivo de perfil
    Given que o navegador está aberto
    And o usuário acessa a URL "https://demo.automationtesting.in/"
    And clique no botão "btn2"
    And o usuário envia a imagem "C:/Users/nino_/Pictures/Bandeira da india.png"
    When o usuario realiza o upload do arquivo
    Then o upload deve ser realizado com sucesso

  Scenario: Campo First Name é obrigatório
    Given que o navegador está aberto
    And o usuário acessa a URL "https://demo.automationtesting.in/Register.html"
    When o usuário não preenche o campo First Name
    And o usuário clica no botão submit "submitbtn"
    Then o usuário deve receber uma mensagem de campo obrigatório no First Name

  Scenario: Campo last Name é obrigatório
    Given que o navegador está aberto
    And o usuário acessa a URL "https://demo.automationtesting.in/Register.html"
    And o usuario  preenche o campo First Name
    When o usuário não preenche o campo Last Name
    And o usuário clica no botão submit "submitbtn"
    Then o usuário deve receber uma mensagem de campo obrigatório no LastName

  Scenario: Campo Email é obrigatório
    Given que o navegador está aberto
    And o usuário acessa a URL "https://demo.automationtesting.in/Register.html"
    And o usuario  preenche o campo First Name
    And o usuario preenche o campo Last Name
    When o usuário não preenche o campo Email
    And o usuário clica no botão submit "submitbtn"
    Then o usuário deve receber uma mensagem de campo obrigatório no Email

  Scenario: Campo Telefone é obrigatório
    Given que o navegador está aberto
    And o usuário acessa a URL "https://demo.automationtesting.in/Register.html"
    And o usuario  preenche o campo First Name
    And o usuario preenche o campo Last Name
    And o usuario preenche o campo e-mail
    When o usuário não preenche o campo Telefone
    And o usuário clica no botão submit "submitbtn"
    Then o usuário deve receber uma mensagem de campo obrigatório no Telefone

  Scenario: Campo Telefone deve ter 10 dígitos
    Given que o navegador está aberto
    And o usuário acessa a URL "https://demo.automationtesting.in/Register.html"
    And o usuario  preenche o campo First Name
    And o usuario preenche o campo Last Name
    And o usuario preenche o campo adress
    And o usuario preenche o campo e-mail
    When o usuário preenche o campo Telefone com "12345"
    And o usuário clica no botão submit "submitbtn"
    Then o usuário deve receber uma mensagem de formato inválido no Telefone

  Scenario: Validação de campo obrigatório do gênero
    Given que o navegador está aberto
    And o usuário acessa a URL "https://demo.automationtesting.in/"
    And clique no botão "btn2"
    And o usuario  preenche o campo First Name
    And o usuario preenche o campo Last Name
    And o usuario preenche o campo adress
    And o usuario preenche o campo e-mail
    And o usuario preenche o campo phone
    When o usuario clicar no botao submit "submitbtn"
    Then o usuário deve receber uma mensagem de campo obrigatório para o gênero


  Scenario: Validação do botão Refresh no cadastro de usuário
    Given que o navegador está aberto
    And o usuário acessa a URL "https://demo.automationtesting.in/"
    And clique no botão "btn2"
    And o usuario preenche todos os campos obrigatórios
    When o usuario clicar no botão Refresh
    Then todos os campos do formulário devem estar limpos

