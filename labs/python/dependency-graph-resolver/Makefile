.PHONY: doctor test test-phase-1 test-phase-2 test-phase-3 test-phase-4
doctor:
	@python3 --version
test:
	python3 -m unittest discover -s tests -v
test-phase-1:
	python3 -m unittest tests.test_phase1_basics -v
test-phase-2:
	python3 -m unittest tests.test_phase1_basics tests.test_phase2_normalization -v
test-phase-3:
	python3 -m unittest tests.test_phase1_basics tests.test_phase2_normalization tests.test_phase3_cycles -v
test-phase-4:
	python3 -m unittest discover -s tests -v
