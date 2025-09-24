//Alunos: Artur Gabriel, Dercley Marciel, Lucas Gusmão, Maria Luma, Nayra Ketlyn, Will Guilherme 
//Turma: 2°ano CTI VESP
package trabalho_extra;

import java.text.NumberFormat;
import java.util.Locale;

public class Trabalho_extra001 {

	public static void main(String[] args) {
		
				
				byte variavelByte001 = 126;
				short variavelShort001 = 130;
				int variavelInt001 = 164654321;
				long variavelLong001 = 2147483648L;
				float variavelFloat001  = 99.9876F;
				double variavelDouble001 = 7645321.12345678;
				boolean variavelBoolean001 = (10 < 30) && (31 < 30);
				boolean variavelBoolean002 = (10 < 30) || (31 < 30);
				boolean variavelBoolean003 = !((10 < 30) || (31 < 30));
				char variavelChar001 = 'A' ;
				char variavelChar002 = '\u0041';
				String nomeProfessorLogica = "Juliano";
				
				
				float ajusteNum = (float) Math.ceil(variavelFloat001 * 100) /100;
				
				Locale Brasil = new Locale("pt", "Brasil");
				NumberFormat formatoBr = NumberFormat.getInstance(Brasil);
				
				Locale EUA = new Locale("en","USA");
				NumberFormat formatoEn = NumberFormat.getInstance(EUA);
				
				System.out.print("**** Estágio 01 - Mostrando valores com a função 'print'"   + "\n");
				System.out.print("\n");
				System.out.print("  Valor da variavel'variavelByte001': " + variavelByte001 + "\n");
				System.out.print("  Valor da variavel 'variavelShor001': " + variavelShort001 + "\n");
				System.out.print("  Valor da variavel 'variavelByte001': " + variavelByte001 + "\n");
				System.out.print("  Valor da variavel 'variavelInt001': " + variavelInt001 + "\n");
				System.out.print("  Valor da variavel 'variavelLong001': " + variavelLong001 + "\n");
				System.out.print("  Valor da variavel 'variavelFloat001 (sem formato)': " + variavelFloat001 + "\n");
				System.out.print("  Valor da variavel 'variavelFloat001 (formato brasileiro)': " + formatoBr.format(ajusteNum) + "\n");
				System.out.print("  Valor da variavel 'variavelFloat001 (formato americano)': " + formatoEn.format(ajusteNum) + "\n");
				System.out.print("  Valor da variavel 'variavelDouble001 (sem formato)': " + variavelDouble001 + "\n");
				System.out.print("  Valor da variavel 'variavelDouble001 (formato brasileiro)': " + formatoBr.format(variavelDouble001) + "\n");
				System.out.print("  Valor da variavel 'variavelDouble001 (formato americano)': " + formatoEn.format(variavelDouble001) + "\n");
				System.out.print("  Valor da variavel 'variavelBoolean001': " + variavelBoolean001 + "\n");
				System.out.print("  Valor da variavel 'variavelBoolean002': " + variavelBoolean002 + "\n");
				System.out.print("  Valor da variavel 'variavelBoolean003': " + variavelBoolean003 + "\n");
				System.out.print("  Valor da variavel 'variavelChar001': " + variavelChar001 + "\n");
				System.out.print("  Valor da variavel 'variavelChar002': " + variavelChar002 + "\n");
				System.out.print("  Valor da variavel 'nomeProfessorLogica': " + nomeProfessorLogica + "\n");
				System.out.print("\n");
				
				System.out.println("**** Estágio 02 - Mostrando valores com a função 'println'");
				System.out.println("");
				System.out.println("  Valor da variavel'variavelByte001': " + variavelByte001);
				System.out.println("  Valor da variavel 'variavelShor001': " + variavelShort001);
				System.out.println("  Valor da variavel 'variavelByte001': " + variavelByte001);
				System.out.println("  Valor da variavel 'variavelInt001': " + variavelInt001);
				System.out.println("  Valor da variavel 'variavelLong001': " + variavelLong001);
				System.out.println("  Valor da variavel 'variavelFloat001 (sem formato)': " + variavelFloat001);
				System.out.println("  Valor da variavel 'variavelFloat001 (formato brasileiro)': " + formatoBr.format(ajusteNum));
				System.out.println("  Valor da variavel 'variavelFloat001 (formato americano)': " + formatoEn.format(ajusteNum));
				System.out.println("  Valor da variavel 'variavelDouble001 (sem formato)': " + variavelDouble001);
				System.out.println("  Valor da variavel 'variavelDouble001 (formato brasileiro)': " + formatoBr.format(variavelDouble001));
				System.out.println("  Valor da variavel 'variavelDouble001 (formato americano)': " + formatoEn.format(variavelDouble001));
				System.out.println("  Valor da variavel 'variavelBoolean001': " + variavelBoolean001);
				System.out.println("  Valor da variavel 'variavelBoolean002': " + variavelBoolean002);
				System.out.println("  Valor da variavel 'variavelBoolean003': " + variavelBoolean003);
				System.out.println("  Valor da variavel 'variavelChar001': " + variavelChar001);
				System.out.println("  Valor da variavel 'variavelChar002': " + variavelChar002);
				System.out.println("  Valor da variavel 'nomeProfessorLogica': " + nomeProfessorLogica);
				System.out.println("");
				
				System.out.printf("**** Estágio 03 - Mostrando valores com a função 'printf'" + "\n");
				System.out.printf("\n");
				System.out.printf("  Valor da variavel'variavelByte001': " + "%d%n", variavelByte001);
				System.out.printf("  Valor da variavel 'variavelShor001': " + "%d%n", variavelShort001);
				System.out.printf("  Valor da variavel 'variavelByte001': " + "%d%n", variavelByte001);
				System.out.printf("  Valor da variavel 'variavelInt001': " + "%d%n", variavelInt001);
				System.out.printf("  Valor da variavel 'variavelLong001': " + "%d%n", variavelLong001);
				System.out.printf("  Valor da variavel 'variavelFloat001 (sem formato)': " + "%f%n", variavelFloat001);
				System.out.printf("  Valor da variavel 'variavelFloat001 (formato brasileiro)': " + "%s%n", formatoBr.format(ajusteNum));
				System.out.printf("  Valor da variavel 'variavelFloat001 (formato americano)': " + "%s%n", formatoEn.format(ajusteNum));
				System.out.printf("  Valor da variavel 'variavelDouble001 (sem formato)': " + "%f%n", variavelDouble001);
				System.out.printf("  Valor da variavel 'variavelDouble001 (formato brasileiro)': " + "%s%n", formatoBr.format(variavelDouble001));
				System.out.printf("  Valor da variavel 'variavelDouble001 (formato americano)': " + "%s%n", formatoEn.format(variavelDouble001));
				System.out.printf("  Valor da variavel 'variavelBoolean001': " + "%b%n", variavelBoolean001);
				System.out.printf("  Valor da variavel 'variavelBoolean002': " + "%b%n", variavelBoolean002);
				System.out.printf("  Valor da variavel 'variavelBoolean003': " + "%b%n", variavelBoolean003);
				System.out.printf("  Valor da variavel 'variavelChar001': " + " %c%n", variavelChar001);
				System.out.printf("  Valor da variavel 'variavelChar002': " + " %c%n", variavelChar002);
				System.out.printf("  Valor da variavel 'nomeProfessorLogica': " + "%s%n", nomeProfessorLogica);

			}

		}