public class Main {
    public static void main(String[] args) {
        GerenciarVetor gerenciarVetor = new GerenciarVetor();
        gerenciarVetor.preencherVetor();
        gerenciarVetor.mergeSort(0, gerenciarVetor.vetor.length-1);
        gerenciarVetor.exibirVetor();
    }
}
