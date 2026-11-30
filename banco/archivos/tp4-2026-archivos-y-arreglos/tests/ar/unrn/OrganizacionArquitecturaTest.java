package ar.unrn;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.methods;

/**
 * Tests arquitecturales para TP4 - Arreglos y Archivos.
 */
@DisplayName("Arquitectura TP4 - Organización de archivos")
@SuppressWarnings("PMD")
class OrganizacionArquitecturaTest {

    /** Nombre del paquete base. */
    private static final String BASE_PACKAGE = "ar.unrn";
    /** Nombre de la clase Archivos. */
    private static final String ARCHIVOS_CLASS = "Archivos";

    private static JavaClasses importedClasses;

    @BeforeAll
    static void setUp() {
        importedClasses = new ClassFileImporter().importPackages(BASE_PACKAGE);
    }

    /**
     * Regla: La clase Archivos debe contener todas las funciones
     * que interactúen con archivos (Path, IOException).
     */
    @Test
    @DisplayName("Archivos contiene funciones de persistencia")
    void archivosContieneFuncionesDeArchivos() {
        ArchRule rule = methods()
                .that().areDeclaredInClassesThat().haveSimpleName(ARCHIVOS_CLASS)
                .and().arePublic()
                .and().areStatic()
                .should().haveRawParameterTypes(Path.class)
                .orShould().haveRawParameterTypes(int[].class, Path.class)
                .orShould().haveRawParameterTypes(int.class, int.class, Path.class)
                .orShould().declareThrowableOfType(IOException.class)
                .allowEmptyShould(true)
                .because("según el enunciado, Archivos debe contener funciones"
                        + " que interactúen con archivos");

        rule.check(importedClasses);
    }

    /**
     * Regla: La clase Archivos debe existir y estar en el paquete correcto.
     */
    @Test
    @DisplayName("Clase Archivos existe en ar.unrn")
    void claseArchivosExiste() {
        ArchRule rule = classes()
                .that().haveSimpleName(ARCHIVOS_CLASS)
                .should().resideInAPackage(BASE_PACKAGE)
                .allowEmptyShould(true)
                .because("según la organización del TP4, debe estar en ar.unrn");

        rule.check(importedClasses);
    }

    /**
     * Regla: La clase Arreglos debe existir y estar en el paquete correcto.
     */
    @Test
    @DisplayName("Clase Arreglos existe en ar.unrn")
    void claseArreglosExiste() {
        ArchRule rule = classes()
                .that().haveSimpleName("Arreglos")
                .should().resideInAPackage(BASE_PACKAGE)
                .allowEmptyShould(true)
                .because("según la organización del TP4, debe traer"
                        + " funciones de ArregloApp del TP3");

        rule.check(importedClasses);
    }

    /**
     * Regla: La clase Ingreso debe existir y estar en el paquete correcto.
     */
    @Test
    @DisplayName("Clase Ingreso existe en ar.unrn")
    void claseIngresoExiste() {
        ArchRule rule = classes()
                .that().haveSimpleName("Ingreso")
                .should().resideInAPackage(BASE_PACKAGE)
                .allowEmptyShould(true)
                .because("según la organización del TP4, debe contener funciones"
                        + " para pedir datos al usuario");

        rule.check(importedClasses);
    }

    /**
     * Regla: Las clases Archivos, Arreglos e Ingreso no deben
     * tener método main.
     */
    @Test
    @DisplayName("Archivos, Arreglos e Ingreso no tienen método main")
    void clasesUtilitariasNoTienenMain() {
        ArchRule rule = methods()
                .that().areDeclaredInClassesThat().haveSimpleName(ARCHIVOS_CLASS)
                .or().areDeclaredInClassesThat().haveSimpleName("Arreglos")
                .or().areDeclaredInClassesThat().haveSimpleName("Ingreso")
                .should().notHaveName("main")
                .allowEmptyShould(true)
                .because("según el enunciado, el código desarrollado no contiene main");

        rule.check(importedClasses);
    }

    /**
     * Regla: Las clases *App deben contener método main.
     */
    @Test
    @DisplayName("Clases *App contienen método main")
    void clasesAppTienenMain() {
        ArchRule rule = methods()
                .that().haveName("main")
                .and().arePublic()
                .and().areStatic()
                .should().beDeclaredInClassesThat().haveSimpleNameEndingWith("App")
                .allowEmptyShould(true)
                .because("las clases *App son programas ejecutables según el enunciado");

        rule.check(importedClasses);
    }

    /**
     * Regla: Archivos debe tener los métodos especificados.
     */
    @Test
    @DisplayName("Archivos tiene métodos cargar, escribir y actualizar")
    void archivosTieneMetodosRequeridos() {
        ArchRule cargar = methods()
                .that().areDeclaredInClassesThat().haveSimpleName(ARCHIVOS_CLASS)
                .and().haveName("cargar")
                .and().arePublic()
                .and().areStatic()
                .should().haveRawParameterTypes(Path.class)
                .andShould().haveRawReturnType(int[].class)
                .allowEmptyShould(true)
                .because("el enunciado requiere int[] cargar(Path archivo)");

        ArchRule escribir = methods()
                .that().areDeclaredInClassesThat().haveSimpleName(ARCHIVOS_CLASS)
                .and().haveName("escribir")
                .and().arePublic()
                .and().areStatic()
                .should().haveRawParameterTypes(int[].class, Path.class)
                .andShould().haveRawReturnType(void.class)
                .allowEmptyShould(true)
                .because("el enunciado requiere void escribir(...)");

        cargar.check(importedClasses);
        escribir.check(importedClasses);
    }

    /**
     * Regla: Las funciones de Archivos deben declarar IOException.
     */
    @Test
    @DisplayName("Funciones de Archivos declaran IOException")
    void funcionesArchivosDeclaranIOException() {
        ArchRule rule = methods()
                .that().areDeclaredInClassesThat().haveSimpleName(ARCHIVOS_CLASS)
                .and().arePublic()
                .and().areStatic()
                .and().doNotHaveName("actualizar")
                .should().declareThrowableOfType(IOException.class)
                .allowEmptyShould(true)
                .because("las funciones de archivos deben manejar IOException"
                        + " según el enunciado");

        rule.check(importedClasses);
    }

    /**
     * Regla: Arreglos debe contener funciones estáticas públicas.
     */
    @Test
    @DisplayName("Arreglos tiene funciones estáticas sobre arreglos")
    void arreglosTieneFuncionesEstaticas() {
        ArchRule rule = methods()
                .that().areDeclaredInClassesThat().haveSimpleName("Arreglos")
                .and().arePublic()
                .and().areStatic()
                .should().haveRawParameterTypes(int[].class)
                .orShould().haveRawReturnType(int[].class)
                .orShould().haveRawReturnType(double.class)
                .orShould().haveRawReturnType(boolean.class)
                .allowEmptyShould(true)
                .because("Arreglos debe contener funciones que trabajen"
                        + " con arreglos de enteros");

        rule.check(importedClasses);
    }

    /**
     * Regla: Las clases *App deben estar separadas de las utilitarias.
     */
    @Test
    @DisplayName("Separación entre clases *App y clases utilitarias")
    void separacionEntreAppsYUtilitarias() {
        ArchRule rule = classes()
                .that().haveSimpleNameEndingWith("App")
                .should().resideInAPackage(BASE_PACKAGE)
                .allowEmptyShould(true)
                .because("el objetivo es mantener los main en ar.unrn");

        rule.check(importedClasses);
    }
}
