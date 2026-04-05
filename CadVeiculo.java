import java.util.ArrayList;
import java.util.List;

List<String> veiculos = new ArrayList<>();

void main() {
    IO.println("Bem vindo aoz Sistema CadVeiculos");
    String menu = """
            MENU DE OPÇÕES
            1 - Cadastrar Veículo;
            2 - Listar Veículos;
            3 - Remover Veículo;
            4 - Editar Veículo;
            5 - Buscar Veículos;
            0 - Sair
            """;
    int opcao;
    do {
        IO.println(menu);
        opcao = Input.scanInt("Digite a opção desejada: ");
        switch (opcao) {
            case 1 -> {
                cadastrar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 2 -> {
                listar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 3 -> {
                excluir();
                IO.readln("Pressione Enter para Continuar");
            }
            case 4 -> {
                editar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 5 -> {
                buscar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 6 -> {
                excluirPorNome();
                IO.readln("Pressione Enter para Continuar");

            }
            case 0 -> {
                IO.println("Volte sempre!!!");
            }
            default -> {
                IO.println("Opção Inválida");
                IO.readln("Pressione Enter para Continuar");
            }

        }
    } while (opcao != 0);

}

void excluir() {
    listar();
    int indice = Input.scanInt("Digite o ínidice do veículo à ser removido: ");
    if (indice > veiculos.size() || indice <= 0)
        IO.println("Veículo não encontrado");
    else {
        veiculos.remove(indice - 1);
        IO.println("Veículo removido com sucesso!");
    }
}

void cadastrar() {
    String veiculo = IO.readln("Digite o nome do novo veículo: ");
    veiculo = veiculo.trim();

    if (veiculo.isEmpty())
        IO.println("Nome do veículo inválido!");
    else {

        boolean jaExiste = false;

        for (String v : veiculos) {
            if (v.equalsIgnoreCase(veiculo)) {
                jaExiste = true;
                break;
            }
        }

        if (jaExiste) {
            IO.println("Erro: Esse veículo já está cadstrado!");
        } else {
            veiculos.add(veiculo);
            IO.println("veiculo cadstrado com sucesso!");
        }
    }

}

void editar() {
    listar();
    String nomeAntigo = IO.readln("Digite o nome do veículo que desja editar: ");

    int indiceEncontrado = -1;

    for (int i = 0; i < veiculos.size(); i++) {
        if (veiculos.get(i).equalsIgnoreCase(nomeAntigo)) {
            indiceEncontrado = i;
            break;
        }
    }

    if (indiceEncontrado != -1) {
        String novoNome = IO.readln("Digite o novo nome para o veículo: ");
        novoNome = novoNome.trim();

        if (novoNome.isEmpty()) {
            IO.println("Nome inválido!");
        } else {
            veiculos.set(indiceEncontrado, novoNome);
            IO.println("Veículo atualizado com sucesso!");
        }
    } else {
        IO.println("Veículo não encontrado na lista.");
    }
}

void buscar() {
    if (veiculos.isEmpty()) {
        IO.println("Não há veículos cadastrados para realizar a busca.");
        return; 
    }

    int total = veiculos.size();
    IO.println("Atualmente existem " + total + " veículos cadastrados no sistema.");

    String busca = IO.readln("Digite o nome do veículo para busca: ");
    boolean encontrado = false;

    for (String veiculo : veiculos) {
        if (veiculo.equalsIgnoreCase(busca.trim())) {
            IO.println("Veículo encontrado: " + veiculo);
            encontrado = true;
        }
    }

    if (!encontrado) {
        IO.println("Veículo '" + busca + "' não foi encontrado.");
    }
}

void listar() {
    if (veiculos.isEmpty()) {
        IO.println("A lista de veículos está vazia!");
    } else {
        IO.println("--- LISTA DE VEÍCULOS ---");
        for (int i = 1; i <= veiculos.size(); i++) {
            IO.println(i + " - " + veiculos.get(i - 1));
        }
    }
}

void excluirPorNome() {
    if (veiculos.isEmpty()) {
        IO.println("A lista está vazia. Não há nada para remover.");
        return;
    }

    String nomeParaRemover = IO.readln("Digite o nome do veículo que deseja remover: ");
    nomeParaRemover = nomeParaRemover.trim();

    boolean removido = false;

    for (int i = 0; i < veiculos.size(); i++) {
        if (veiculos.get(i).equalsIgnoreCase(nomeParaRemover)) {
            veiculos.remove(i);
            removido = true;
            IO.println("Veículo '" + nomeParaRemover + "' removido com sucesso!");
            break; // Para após a primeira remoção encontrada
        }
    }

    if (!removido) {
        IO.println("Erro: Veículo '" + nomeParaRemover + "' não encontrado.");
    }
}
