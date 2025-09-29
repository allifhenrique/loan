package com.simulation.credits.loan.arch;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packages = "com.simulation.credits.loan",
        importOptions = ImportOption.DoNotIncludeTests.class
)
public class ArchitectureRulesTest {

    //Esse teste tem como objetivo garantir que o service acesse apenas os pacotes http e domain
    @ArchTest
    public static final ArchRule serviceShouldOnlyAccessHttpPackage =
            com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes()
                    .that().resideInAPackage("..service..")
                    .should().onlyDependOnClassesThat()
                    .resideInAnyPackage("..http..", "..domain..")
                    .allowEmptyShould(true);
}
