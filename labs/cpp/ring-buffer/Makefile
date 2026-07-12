.PHONY: doctor configure test test-phase-1 test-phase-2 test-phase-3 test-phase-4 clean
doctor:
	@cmake --version && $${CXX:-c++} --version
configure:
	cmake -S . -B build -DCMAKE_BUILD_TYPE=Debug
test: configure
	cmake --build build && (cd build && ctest --output-on-failure)
test-phase-1: configure
	cmake --build build && (cd build && ctest -R 'phase1' --output-on-failure)
test-phase-2: configure
	cmake --build build && (cd build && ctest -R 'phase1|phase2' --output-on-failure)
test-phase-3: configure
	cmake --build build && (cd build && ctest -R 'phase1|phase2|phase3' --output-on-failure)
test-phase-4: test
clean:
	rm -rf build
