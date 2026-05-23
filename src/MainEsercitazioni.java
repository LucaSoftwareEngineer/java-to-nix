import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import classi.Pecora;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class MainEsercitazioni {

	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		// TODO Auto-generated method stub

		//Mi recupero tutti i componenti della classe Pecora
		Class<?> pecoraClasse = Class.forName("classi.Pecora");
		Constructor<?> pecoraCostruttore = pecoraClasse.getConstructor(String.class, Integer.class);
		Method metodoGetNome = pecoraClasse.getMethod("getNome");
		Method metodoSetNome = pecoraClasse.getMethod("setNome", String.class);
		Method metodoGetEta = pecoraClasse.getMethod("getEta");
		Method metodoSetEta = pecoraClasse.getMethod("setEta", Integer.class);
		
		//Recupero le instanze
		Pecora p1 = (Pecora) pecoraCostruttore.newInstance("Eugenia", 10);
		Pecora p2 = (Pecora) pecoraCostruttore.newInstance("Fernanda", 8);
		
		log.debug(p1.getNome());
		log.debug(p2.getNome());
		
		p1.setNome("Eugenia 11");
		p2.setNome("Fernanda 11");
		
		log.debug(p1.getNome());
		log.debug(p2.getNome());
		
		esercizio1();
	}
	
	public static void esercizio1() throws ClassNotFoundException, NoSuchMethodException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		
		Class pecoraClasse = Class.forName("classi.Pecora");
		Constructor pecoraCostruttore = pecoraClasse.getConstructor(String.class, Integer.class);
		Method pecoraGetNome = pecoraClasse.getMethod("getNome");
		Method pecoraGetEta = pecoraClasse.getMethod("getEta");
		Method pecoraSetNome = pecoraClasse.getMethod("setNome", String.class);
		Method pecoraSetEta = pecoraClasse.getMethod("setEta", Integer.class);
		
		Pecora pecora = (Pecora) pecoraCostruttore.newInstance("pippo", 10);
		pecoraSetNome.invoke(pecora, "pippa");
		pecoraSetEta.invoke(pecora, 20);
		log.debug("{}", pecoraGetNome.invoke(pecora));
		log.debug("{}", pecoraGetEta.invoke(pecora));
	}

}
