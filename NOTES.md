## Maven Learning
How to identify which reactor module is depending on other modules?

You can ask Maven to show the dependency tree for one module:
```bash
mvn -pl employee-rest dependency:tree
```

To see the modules Maven includes because they’re prerequisites of employee-rest:
```bash
mvn -pl employee-rest -am validate
```

To select employee-common and the modules that depend on it:
```bash
mvn -pl employee-common -amd validate
```

The root POM aggregating modules, and modules inheriting from it as their parent, don’t by themselves mean those modules depend on each other.