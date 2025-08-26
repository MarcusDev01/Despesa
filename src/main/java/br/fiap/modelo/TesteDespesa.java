package br.fiap.modelo;



import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TesteDespesa {
    public static void main(String[] args) {
        DespesDAO dao = new DespesDAO();
        String data = "26/08/2025";
        DateTimeFormatter mascara = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//        Despesa despesa = new Despesa();
//        //despesa.setId(101L);
//        despesa.setDescricao("finaciamento do carro");
//        despesa.setValor(2500.0);
//        despesa.setData(LocalDate.parse(data, mascara));
//        despesa.setCategoria(new Categoria(50L, ""));
//        dao.inserir(despesa);

        //teste para listar todas as despesas

//        List<Despesa>list=dao.listar();
//
//        for(Despesa despesa: list){
//            System.out.println(despesa.getId());
//            System.out.println(despesa.getDescricao());
//            System.out.println("R$ " + despesa.getValor());
//            System.out.println(despesa.getData().format(mascara));
//            System.out.println();
//        }

        List<Despesa> lista = dao.relatorio();
        for (Despesa despesa : lista) {

            System.out.println(despesa.getDescricao());
            System.out.println("R$ " + despesa.getValor());
            System.out.println(despesa.getData().format(mascara));
            System.out.println(despesa.getCategoria().getCategoria());
            System.out.println();
        }
    }
}
