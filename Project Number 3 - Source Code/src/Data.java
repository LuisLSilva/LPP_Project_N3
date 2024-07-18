import java.time.LocalDate;

public class Data {

    private int dia;
    private int mes;
    private int ano;

    //Constructor sem argumentos
    public Data(){
        this.dia = 1;
        this.mes = 1;
        this.ano = 1900;
    }

    //Constructor com argumentos
    public Data(int dia, int mes, int ano){
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    //Constructor de cópia
    public Data(Data data){
        this.dia = data.dia;
        this.mes = data.mes;
        this.ano = data.ano;
    }

    public int getDia() {
        return dia;
    }


    public int getMes() {
        return mes;
    }

    public int getAno() {
        return ano;
    }

    public void setDia(int dia) {

        if(dia>=1 && dia <=31){
            this.dia = dia;
        }
        else{
            System.out.println("O número de dia introduzido, necessita de ser de 1 a 31.");
        }
    }

    public void setMes(int mes) {

        if(mes>=1 && mes<=12) {
            this.mes = mes;
        }
        else{
            System.out.println("O número do mês introduzido, necessita de ser de 1 a 12.");
        }
    }

    public void setAno(int ano) {

        if(ano>=1900 && ano<=2100) {
            this.ano = ano;
        }
        else{
            System.out.println("O número do ano introduzido, necessita de ser de entre 1900 e 2100.");
        }
    }

    // Método toString
    @Override
    public String toString() {

        //    return String.format(formatoPadrao, dia, mes, ano);
        return null;
    }

    // Método equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Data outraData = (Data) obj;
        return dia == outraData.dia && mes == outraData.mes && ano == outraData.ano;
    }

    // Método clone
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    // Método para colocar um objeto com a data do sistema
    public void setDataAtual() {
        LocalDate dataAtual = LocalDate.now();
        this.dia = dataAtual.getDayOfMonth();
        this.mes = dataAtual.getMonthValue();
        this.ano = dataAtual.getYear();

        System.out.println("A data do sistema: dia:"+ this.dia + ", mês: "+ this.mes + " , ano: "+this.ano);
    }

    // Método para retornar o número de dias decorridos desde a data de referência
    public int diasDecorridosDesdeReferencia() {
        LocalDate dataReferencia = LocalDate.of(1900, 1, 1);
        LocalDate dataAtual = LocalDate.of(ano, mes, dia);

        int numberDays = (int) (dataAtual.toEpochDay() - dataReferencia.toEpochDay());

        return numberDays;
    }

    // Método para indicar se um objeto contém uma data de um ano bissexto
    public boolean isAnoBissexto() {

        return (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);
    }

    // Método para acessar o formato de apresentação da data
    public static String getFormatoPadrao() {
        //    return formatoPadrao;
        return null;
    }

    // Método para alterar o formato de apresentação da data
    public static void setFormatoPadrao(String novoFormato) {
        //    formatoPadrao = novoFormato;
    }
}
