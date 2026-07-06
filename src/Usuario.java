public class Usuario {
    private String senha;

    public Usuario(String senha) {
        this.senha = senha;
    }

    public void setSenha(String senhaAtual, String novaSenha) {
        if(senhaAtual.equals(this.senha)) {
            this.senha = novaSenha;
            System.out.printf("Senha alterada com sucesso!");
        } else {
            System.out.printf("Senha atual incorreta. A senha não foi alterada.");
        }

    }
}
