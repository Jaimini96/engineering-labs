.PHONY: doctor test test-phase-1 test-phase-2 test-phase-3 test-phase-4 lint
doctor:
	@java -version && mvn -version
test:
	mvn test
test-phase-1:
	mvn test -Dgroups=phase1
test-phase-2:
	mvn test -Dgroups=phase1,phase2
test-phase-3:
	mvn test -Dgroups=phase1,phase2,phase3
test-phase-4:
	mvn test -Dgroups=phase1,phase2,phase3,phase4
lint:
	mvn spotless:check -DskipTests
