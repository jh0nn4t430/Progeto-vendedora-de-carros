package com.lennonproject.compraevendacarros;

import javax.swing.JOptionPane;

public class FaturamentoDiario {

    private double totalFaturado;

    public FaturamentoDiario() {
        this.totalFaturado = 0;
    }

    public void adicionarVenda(double valorVenda) {
        totalFaturado += valorVenda;
    }

    public void consultarFaturamento() {

        int opcao = JOptionPane.showConfirmDialog(
                null,
                "Deseja visualizar o faturamento diário da empresa?",
                "Consulta de Faturamento",
                JOptionPane.YES_NO_OPTION
        );

        if (opcao == JOptionPane.YES_OPTION) {

            JOptionPane.showMessageDialog(
                    null,
                    "===== FATURAMENTO DIÁRIO ====="
                    + "\nTotal faturado hoje: R$ "
                    + String.format("%.2f", totalFaturado),
                    "Faturamento Diário",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}