# BiCIAM — Biblioteca de Algoritmos Metaheurísticos

[![CI Pipeline](https://github.com/taniamartinrodriguez/lab-dht-bicam-martin-rodriguez/actions/workflows/ci-pipeline.yml/badge.svg)](https://github.com/taniamartinrodriguez/lab-dht-bicam-martin-rodriguez/actions/workflows/ci-pipeline.yml)
[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=taniamartinrodriguez_lab-dht-bicam-martin-rodriguez&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=taniamartinrodriguez_lab-dht-bicam-martin-rodriguez)
[![Coverage](https://sonarcloud.io/api/project_badges/measure?project=taniamartinrodriguez_lab-dht-bicam-martin-rodriguez&metric=coverage)](https://sonarcloud.io/summary/new_code?id=taniamartinrodriguez_lab-dht-bicam-martin-rodriguez)

Proyecto Maven en Java 17 para la asignatura **Laboratorio de Desarrollo y Herramientas (ULL)**.

## Pipeline de Integración Continua (GitHub Actions)

Configurado en [`.github/workflows/ci-pipeline.yml`](.github/workflows/ci-pipeline.yml), se ejecuta automáticamente en cada `push` a `main`/`master` y en cada `pull_request`:

1. **A. Build & Unit Test**: Compilación con Maven y ejecución de pruebas unitarias JUnit 5 (`mvn clean verify`).
2. **B. Quality & Security Analysis**: Generación de informes de cobertura (JaCoCo), análisis estático (PMD, Checkstyle, SpotBugs) y auditoría de dependencias (OWASP Dependency-Check). Falla si se detectan vulnerabilidades de criticidad alta.
3. **C. SonarCloud Scan**: Envío de métricas y cobertura a SonarCloud con verificación obligatoria del Quality Gate (`sonar.qualitygate.wait=true`).
4. **D. Package & Publish Artifact**: Empaquetado del artefacto `.jar` y publicación como artifact en GitHub Actions.

## Evidencias de Ejecución (Práctica 6)

- **Ejecución exitosa (todas las etapas en verde + artefacto `.jar` generado)**: [Run #50395556732](https://github.com/taniamartinrodriguez/lab-dht-bicam-martin-rodriguez/actions/runs/50395556732) (commit `4ff071a`)
- **Ejecución fallida (simulación de fallo en prueba unitaria JUnit 5, detención en etapa A)**: [Run #50397421201](https://github.com/taniamartinrodriguez/lab-dht-bicam-martin-rodriguez/actions/runs/50397421201) ([PR #8](https://github.com/taniamartinrodriguez/lab-dht-bicam-martin-rodriguez/pull/8))
