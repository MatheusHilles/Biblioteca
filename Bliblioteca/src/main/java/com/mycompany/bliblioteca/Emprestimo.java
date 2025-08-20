
package com.mycompany.bliblioteca;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {

    Livro livro;
    Usuario usuario;
    LocalDate dataRetirada;
    LocalDate dataDevolucao;
    LocalDate dataDevolucaoEfetiva;


    public Emprestimo(Livro livro, Usuario usuario) {
        this.livro = livro;
        this.usuario = usuario;
        
        dataRetirada = LocalDate.now();
        dataDevolucao = dataRetirada.plusDays(7);
        livro.setDisponivel(false);
    }
    
    public void registraDevolucao(){
        
        dataDevolucaoEfetiva = LocalDate.now();
        livro.setDisponivel(true);
    }
    
    public void atrasoDevolucao() {
        if (dataDevolucaoEfetiva == null) {
            return;
            
        } 
        
        if (dataDevolucaoEfetiva.isAfter(dataDevolucao)) {
            
        }
    }
    
    public int calcularAtraso() {

        LocalDate dataReferencia = (dataDevolucaoEfetiva != null) ? dataDevolucaoEfetiva : LocalDate.now();

        long dias = ChronoUnit.DAYS.between(dataDevolucao, dataReferencia);
        
        return (dias > 0) ? (int) dias : 0;
    }
    
    
}
