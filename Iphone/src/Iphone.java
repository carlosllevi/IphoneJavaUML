public class Iphone implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet {


    @Override
    public void ligar(String numero) {
        System.out.println("Chamando " + numero);
    }

    @Override
    public void atender() {
        System.out.println("Chamada Iniciada");
    }

    @Override
    public void iniciarCorreioVoz() {
        System.out.println("Correio de voz Iniciado");
    }

    @Override
    public void exibirPagina(String url) {
        System.out.println("Exibindo" + url);
    }

    @Override
    public void adicionarNovaAba() {
        System.out.println("Nova aba adicionada");
    }

    @Override
    public void atualizarPagina() {
        System.out.println("Pagian atualizada");
    }

    @Override
    public void tocar() {
        System.out.println("Tocando música");
    }

    @Override
    public void pausar() {
        System.out.println("Música Pausada");
    }

    @Override
    public void selecionarMusica(String musica) {
        System.out.println(musica + " Selecionada");
    }
}
