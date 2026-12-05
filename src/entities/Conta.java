package entities;

public class Conta {

  private Integer numero;
  private String titular;
  protected Double saldo;

  public Conta() {
  }

  public Conta(Integer numero, Double saldo, String  titular) {
    this.numero = numero;
    this.saldo = saldo;
    this. titular =  titular;
  }

  public Integer getNumero() {
    return numero;
  }

  public void setNumero(Integer numero) {
    this.numero = numero;
  }

  public String getTiluar() {
    return  titular;
  }

  public void setTiluar(String titular) {
    this. titular = titular;
  }

  public Double getSaldo() {
    return saldo;
  }

  public void sacar(double quantia) {
    saldo -= quantia;
  }

  public void depositar(double quantia) {
    saldo += quantia;
  }

}
