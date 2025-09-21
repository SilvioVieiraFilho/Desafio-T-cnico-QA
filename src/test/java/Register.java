import com.github.javafaker.Faker;
import io.cucumber.java.it.Quando;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Então;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Register {
    protected static WebDriver driver;
    WebDriverWait wait;

    private WebDriver navegador;
    private Faker faker = new Faker();


    public static WebDriver getDriver() {
        if (driver == null) {
            String caminhoChrome = "C:/Program Files/Google/Chrome/Application/chrome_123.exe";
            File chromeFile = new File(caminhoChrome);
            if (!chromeFile.exists()) {
                throw new RuntimeException("Chrome personalizado não encontrado no caminho: " + caminhoChrome);
            }

            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            options.setBinary(caminhoChrome);
            options.addArguments("--start-maximized");

            driver = new ChromeDriver(options);
        }
        return driver;
    }

    @After
    public void fecharBrowser() {
        if (navegador != null) {
            navegador.quit();
        }
    }


    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    @Dado("que o navegador está aberto")
    public void queONavegadorEstaAberto() {
        // Navegador já está aberto no Before
    }

    @E("o usuário acessa a URL {string}")
    public void oUsuariocessaURL(String url) {
        getDriver().get(url);
    }

    @E("clique no botão {string}")
    public void cliquenobotãoSkipSigin(String botaoClasse) {
        getDriver().findElement(By.id(botaoClasse)).click();
    }

    @E("o usuario  preenche o campo First Name")
    public void preencheFirstName() {
        String nome = faker.name().firstName();
        getDriver().findElement(By.cssSelector("input[ng-model='FirstName']")).sendKeys(nome);
        System.out.print(nome);
    }

    @E("o usuario preenche o campo Last Name")
    public void preencheLastName() {
        String Lastname = faker.name().lastName();
        getDriver().findElement(By.cssSelector("input[ng-model='LastName']")).sendKeys(Lastname);
    }

    @E("o usuario preenche o campo adress")
    public void preencheAdress() {
        String endereco = faker.address().fullAddress();
        getDriver().findElement(By.cssSelector(
                "textarea[ng-model='Adress']")).sendKeys(endereco);
    }

    @E("o usuario preenche o campo e-mail")
    public void preencheEmail() {
        String email = faker.internet().emailAddress();
        getDriver().findElement(By.cssSelector("input[ng-model='EmailAdress']")).sendKeys(email);
    }

    @E("o usuario preenche o campo phone")
    public void preenchePhone() {
        String numero10Digitos = faker.number().digits(10);
        getDriver().findElement(By.cssSelector("input[ng-model='Phone']")).sendKeys(numero10Digitos);
    }

    @E("clique no button Male")
    public void preencheButtonMale() {
        getDriver().findElement(By.cssSelector("input[ng-model='radiovalue']")).click();
    }

    @E("clique na checkbox Movie {string}")
    public void preencheCheckboxMovie(String checkmovie) {
        getDriver().findElement(By.id(checkmovie)).click();

    }

    @E("o usuário seleciona o idioma English")
    public void selecionaIdiomaEnglish() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        // Abre o dropdown
        getDriver().findElement(By.id("msdd")).click();

        WebElement opcaoEnglish = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='English']") //
        ));
        opcaoEnglish.click();
    }

    @E("o usuário seleciona a skill")
    public void selecionaSkill() {


        // Abre o dropdown
        getDriver().findElement(By.id("msdd")).click();

        // Clica na opção English
        driver.findElement(By.xpath("//a[text()='English']")).click();
    }

    @E("o usuário seleciona a skill {string}")
    public void selecionaSkill(String skill) {
        // Localiza o select
        WebElement selectElement = getDriver().findElement(By.id("Skills"));
        // Cria objeto Select
        Select skillsDropdown = new Select(selectElement);
        // Seleciona pelo texto visível
        skillsDropdown.selectByVisibleText(skill);
    }

    @E("o usuario seleciona o country {string}")
    public void selecionarCountry(String country) {
        WebElement selectCountry = getDriver().findElement(By.id("country"));
        Select countryDropdown = new Select(selectCountry);
        countryDropdown.selectByVisibleText(country);

    }

    @E("o usuario seleciona o years Date of birth {string}")
    public void selecionarAno(String ano) {
        WebElement selectYear = getDriver().findElement(By.id("yearbox"));
        Select yearDropdown = new Select(selectYear);
        yearDropdown.selectByVisibleText(ano);
    }

    @E("o usuario seleciona o mounth Date of birth {string}")
    public void selecionarMes(String mes) {
        WebElement selectMonth = driver.findElement(By.xpath("//select[@ng-model='monthbox']"));
        Select monthDropdown = new Select(selectMonth);
        monthDropdown.selectByVisibleText(mes);


    }

    @E("o usuario seleciona o day Date of birth {string}")
    public void selecionarDia(String dia) {
        WebElement selectDay = getDriver().findElement(By.id("daybox"));
        Select yearDropdown = new Select(selectDay);
        yearDropdown.selectByVisibleText(dia);


    }

    @E("o usuario preenche o campo password {string}")
    public void preencheoCampoPassword(String password) {
        getDriver().findElement(By.id("firstpassword")).sendKeys(password);
    }

    @E("o usuario preenche o campo ConfirmPassword {string}")
    public void preencheoCampoConfirmPassword(String password) {
        getDriver().findElement(By.id("secondpassword")).sendKeys(password);
    }

    @E("o usuário envia a imagem {string}")
    public void enviaImagem(String caminhoArquivo) {
        WebElement uploadElement = driver.findElement(By.id("imagesrc"));
        uploadElement.sendKeys(caminhoArquivo);
    }

    @E("o usuário clica no botão submit {string}")
    public void clicanrobotaosubmit(String botaosubmit) {
        getDriver().findElement(By.id(botaosubmit)).click();
    }

    @E("o usuario NÃO seleciona nenhum country")
    public void usuarioNaoSelecionaCountry() {
        // Localiza o container da combobox (Select2)
        WebElement combo = getDriver().findElement(By.id("select2-country-container"));

        // Pega o texto que aparece dentro da combo (label selecionada)
        String valorSelecionado = combo.getText();

        // Valida que está vazio ou com o placeholder
        Assert.assertTrue(
                "O campo Country não deveria ter valor selecionado!",
                valorSelecionado == null || valorSelecionado.isEmpty() || valorSelecionado.equals("Select Country")
        );
    }
    @E("o usuario preenche todos os campos obrigatórios")
    public void usuarioPreencheTodosOsCamposObrigatorios() {
        // First Name
        WebElement firstName = getDriver().findElement(By.xpath("//input[@placeholder='First Name']"));
        firstName.sendKeys("Silvio");

        // Last Name
        WebElement lastName = getDriver().findElement(By.xpath("//input[@placeholder='Last Name']"));
        lastName.sendKeys("Rodrigues");

        // Address
        WebElement address = getDriver().findElement(By.tagName("textarea"));
        address.sendKeys("Rua Exemplo, 123 - São Paulo");

        // Email
        WebElement email = getDriver().findElement(By.xpath("//input[@type='email']"));
        email.sendKeys("teste@email.com");

        // Phone
        WebElement phone = getDriver().findElement(By.xpath("//input[@type='tel']"));
        phone.sendKeys("11999999999");

        // Gender (radio button Male)
        WebElement male = getDriver().findElement(By.xpath("//input[@value='Male']"));
        male.click();

        // Hobbies (Movies checkbox)
        WebElement movies = getDriver().findElement(By.id("checkbox2"));
        movies.click();

        // Language (abre a lista e seleciona English)
        WebElement languageBox = getDriver().findElement(By.id("msdd"));
        languageBox.click();
        WebElement english = getDriver().findElement(By.xpath("//a[text()='English']"));
        english.click();

        // Skills (select padrão)
        Select skills = new Select(getDriver().findElement(By.id("Skills")));
        skills.selectByVisibleText("Python");

        // Country (Select2 customizado → abre e seleciona India)
        WebElement countryDropdown = getDriver().findElement(By.xpath("//span[@role='combobox']"));
        countryDropdown.click();
        WebElement country = getDriver().findElement(By.xpath("//li[text()='India']"));
        country.click();

        // Date of Birth → ano
        Select year = new Select(getDriver().findElement(By.id("yearbox")));
        year.selectByVisibleText("2000");

        // Date of Birth → mês
        Select month = new Select(getDriver().findElement(By.xpath("//select[@placeholder='Month']")));
        month.selectByVisibleText("April");

        // Date of Birth → dia
        Select day = new Select(getDriver().findElement(By.id("daybox")));
        day.selectByVisibleText("20");

        // Password
        WebElement password = getDriver().findElement(By.id("firstpassword"));
        password.sendKeys("12345");

        // Confirm Password
        WebElement confirmPassword = getDriver().findElement(By.id("secondpassword"));
        confirmPassword.sendKeys("12345");
    }

    @Quando("o usuario clicar no botão Refresh")
    public void usuarioClicaNoBotaoRefresh() {
        WebElement refreshButton = getDriver().findElement(By.id("Button1"));
        refreshButton.click();
    }

    @Quando("o usuario clicar no botao submit {string}")
    public void clicanobotaosubmit(String botaosubmit) {
        getDriver().findElement(By.id(botaosubmit)).click();
    }


    @Quando("o usuario realiza o upload do arquivo")
    public void o_usuario_realiza_o_upload_do_arquivo() {
        WebElement uploadInput = getDriver().findElement(By.id("imagesrc"));
        uploadInput.sendKeys("C:/Users/nino_/Pictures/Bandeira da india.png");
    }

    @Quando("o usuário não preenche o campo First Name")
    public void naoPreencheFirstName() {
        WebElement firstName = getDriver().findElement(By.cssSelector("input[ng-model='FirstName']"));
        firstName.clear();
    }

    @Quando("o usuário não preenche o campo Last Name")
    public void naoPreencheSecondName() {
        WebElement lastName = getDriver().findElement(By.cssSelector("input[ng-model='LastName']"));
        lastName.clear();
    }

    @Quando("o usuário não preenche o campo Email")
    public void naoPreencheEmail() {
        WebElement email = getDriver().findElement(By.cssSelector("input[ng-model='EmailAdress']"));
        email.clear();
    }

    @Quando("o usuário não preenche o campo Telefone")
    public void naoPreencheTelefone() {
        WebElement phone = driver.findElement(By.cssSelector("input[ng-model='Phone']"));
        phone.clear();
    }

    @Quando("o usuário preenche o campo Telefone com {string}")
    public void preencheTelefone(String numero) {
        WebElement phone = driver.findElement(By.cssSelector("input[ng-model='Phone']"));
        phone.clear();
        phone.sendKeys(numero);
    }

    @Entao("o usuario recebera uma mensagem de campo obrigatorio")
    public void usuarioReceberaMensagem() {
        WebElement selectElement = getDriver().findElement(By.id("countries"));
        Select select = new Select(selectElement);

        String selectedOption = select.getFirstSelectedOption().getText();
        Assert.assertTrue(selectedOption.equals("Selecione um item da lista.")  || selectedOption.equals("Select Country"));
    }

    @Entao("o upload deve ser realizado com sucesso")
    public void validarUpload() {
        WebElement uploadElement = getDriver().findElement(By.id("imagesrc"));
        String valorInput = uploadElement.getAttribute("value");

        // Valida se o valor contém o nome do arquivo enviado
        Assert.assertTrue(valorInput.contains("Bandeira da india.png"));
    }

    @Entao("o usuário deve receber uma mensagem de campo obrigatório no First Name")
    public void validaMensagemCampoObrigatorio() {
        WebElement firstName = driver.findElement(By.cssSelector("input[ng-model='FirstName']"));
        String required = firstName.getAttribute("required");
        Assert.assertEquals("true", required);


    }

    @Entao("o usuário deve receber uma mensagem de campo obrigatório no LastName")
    public void validaMensagemCampoObrigatoriolastname() {
        WebElement lastName = driver.findElement(By.cssSelector("input[ng-model='LastName']"));
        String required = lastName.getAttribute("required");
        Assert.assertEquals("true", required);


    }

    @Entao("o usuário deve receber uma mensagem de campo obrigatório no Email")
    public void validaMensagemCampoObrigatorioEmail() {
        WebElement email = getDriver().findElement(By.cssSelector("input[ng-model='EmailAdress']"));


        String required = email.getAttribute("required");
        Assert.assertEquals("true", required);

    }

    @Entao("o usuário deve receber uma mensagem de campo obrigatório no Telefone")
    public void validaTelefoneObrigatorio() {
        WebElement phone = getDriver().findElement(By.cssSelector("input[ng-model='Phone']"));
        String required = phone.getAttribute("required");
        Assert.assertEquals("true", required);
    }

    @Entao("o usuário deve receber uma mensagem de formato inválido no Telefone")
    public void validaTelefoneFormato() {
        WebElement phone = driver.findElement(By.cssSelector("input[ng-model='Phone']"));
        String pattern = phone.getAttribute("pattern");
        String valor = phone.getAttribute("value");
        boolean match = valor.matches(pattern);
        Assert.assertFalse("É preciso que o formato corresponda ao exigido.", match);
        System.out.print(match);
    }

    @Quando("o usuário tenta submeter o formulário sem selecionar o gênero")
    public void tentaSubmeterFormularioSemGenero() {
        getDriver().findElement(By.id("submitbtn")).click();
    }

    @Então("o usuário deve receber uma mensagem de campo obrigatório para o gênero")
    public void validaCampoObrigatorioGenero() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));


        By maleRadioRequired = By.cssSelector("input[type='radio'][value='Male'][required]");
        WebElement maleRadio = wait.until(ExpectedConditions.presenceOfElementLocated(maleRadioRequired));


        wait.until(ExpectedConditions.attributeContains(maleRadio, "class", "ng-invalid-required"));


        if (maleRadio.getAttribute("class").contains("ng-invalid-required")) {
            System.out.println("Validação OK: Campo obrigatório do gênero não foi preenchido.");
        } else {
            throw new AssertionError("Falha: Campo obrigatório do gênero não foi identificado como inválido.");
        }
    }

    @Entao("todos os campos do formulário devem estar limpos")
    public void todosCamposDevemEstarLimpos() {
        // Exemplo para alguns campos, você adiciona os que tiver no form
        WebElement firstName = getDriver().findElement(By.xpath("//input[@placeholder='First Name']"));
        WebElement lastName = getDriver().findElement(By.xpath("//input[@placeholder='Last Name']"));
        WebElement address = getDriver().findElement(By.tagName("textarea"));
        WebElement email = getDriver().findElement(By.xpath("//input[@type='email']"));
        WebElement phone = getDriver().findElement(By.xpath("//input[@type='tel']"));

        Assert.assertEquals("", firstName.getAttribute("value"));
        Assert.assertEquals("", lastName.getAttribute("value"));
        Assert.assertEquals("", address.getAttribute("value"));
        Assert.assertEquals("", email.getAttribute("value"));
        Assert.assertEquals("", phone.getAttribute("value"));
    }
}















