.PHONY: doctor test test-phase-1 test-phase-2 test-phase-3 test-phase-4
doctor:
	@python3 --version
test:
	python3 -m unittest discover -s tests -v
test-phase-1:
	python3 -m unittest tests.test_phase1_counting -v
test-phase-2:
	python3 -m unittest tests.test_phase1_counting tests.test_phase2_ranking -v
test-phase-3:
	python3 -m unittest tests.test_phase1_counting tests.test_phase2_ranking tests.test_phase3_merge -v
test-phase-4:
	python3 -m unittest discover -s tests -v
