.PHONY: doctor test test-phase-1 test-phase-2 test-phase-3 test-phase-4 lint
doctor:
	@python3 --version
test:
	python3 -m unittest discover -s tests -v
test-phase-1:
	python3 -m unittest tests.test_phase1 -v
test-phase-2:
	python3 -m unittest tests.test_phase1 tests.test_phase2 -v
test-phase-3:
	python3 -m unittest tests.test_phase1 tests.test_phase2 tests.test_phase3 -v
test-phase-4: test
lint:
	python3 -m ruff format --check . && python3 -m ruff check .
