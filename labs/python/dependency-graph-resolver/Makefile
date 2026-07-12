.PHONY: doctor test test-phase-1 test-phase-2 test-phase-3
doctor:
	@python3 --version
test:
	python3 -m unittest discover -s tests -v
test-phase-1:
	python3 -m unittest tests.test_resolver.Phase1 -v
test-phase-2:
	python3 -m unittest tests.test_resolver.Phase1 tests.test_resolver.Phase2 -v
test-phase-3:
	python3 -m unittest discover -s tests -v
