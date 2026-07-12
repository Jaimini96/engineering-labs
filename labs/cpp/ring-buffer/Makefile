.PHONY: doctor configure test test-phase-1 test-phase-2 test-phase-3 clean
doctor:
	@cmake --version && $${CXX:-c++} --version
configure:
	cmake -S . -B build -DCMAKE_BUILD_TYPE=Debug
test test-phase-1 test-phase-2 test-phase-3: configure
	cmake --build build && ctest --test-dir build --output-on-failure
clean:
	rm -rf build
