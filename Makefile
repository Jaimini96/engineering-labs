.PHONY: lint format-check

lint: format-check
	python3 -m ruff check labs/python

format-check:
	python3 -m ruff format --check labs/python
	clang-format --dry-run --Werror $$(find labs/cpp -type f \( -name '*.cpp' -o -name '*.hpp' \))
	@echo "Run each Java lab's 'mvn spotless:check' to verify Java formatting."
