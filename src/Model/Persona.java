package Model;

public class Persona {
	private String nome;
	private String cognome;
	private String cf;
	private String username;
	private String password;
	
	public Persona(String nome, String cognome, String cf, String username) {
		this.nome=nome;
		this.cognome=cognome;
		this.cf=cf;
		this.username=username;
		this.password="ChangeMe";
	}
	
	
	// 	Questo costruttore verrà usato solamente quando andremo a leggere un conto dal db per non resettare la pass
	// a quella di default
	public Persona(String nome, String cognome, String cf, String username, String password) {
		this.nome=nome;
		this.cognome=cognome;
		this.cf=cf;
		this.username=username;
		this.password=password;
	}
	
	public void setUsername(String username) {
		this.username = username;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getUsername() {
		return username;
	}
	public String getPassword() {
		return password;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCognome() {
		return cognome;
	}
	public void setCognome(String cognome) {
		this.cognome = cognome;
	}
	public String getCf() {
		return cf;
	}
	public void setCf(String cf) {
		this.cf = cf;
	}
	
}
