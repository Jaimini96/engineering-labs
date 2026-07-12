# IDE Setup

Open the directory of one lab, rather than the entire repository, so the IDE detects a single focused project and its test framework.

## Java with IntelliJ IDEA

1. Choose **File → Open** and select the lab directory containing `pom.xml`.
2. Select **Open as Project** and allow Maven import to finish.
3. Open the test class under `src/test/java`.
4. Use the green gutter button beside a test method or class to run it. Choose **Debug** from the same menu to use breakpoints and inspect concurrent state.

JUnit tags correspond to learning phases. IntelliJ can run an individual test, a whole class, or a tag-based configuration. The Maven tool window provides the same project lifecycle as the command-line targets.

## Python with VS Code

1. Open the individual lab directory.
2. Install the official Python extension if VS Code requests it.
3. Choose **Python: Select Interpreter** and select Python 3.11 or newer.
4. Open the Testing panel and configure `unittest` with `tests` as the test directory if discovery is not automatic.
5. Use the play or debug icon beside a test class or method.

PyCharm users can open the same directory, mark it as a Python project, and run tests from the gutter without additional project files.

## C++ with CLion or VS Code

For CLion, open the lab directory containing `CMakeLists.txt`, allow CMake configuration to complete, and run or debug the test executable from the gutter.

For VS Code, install the C/C++ and CMake Tools extensions, open the individual lab directory, choose a compiler kit, and run **CMake: Configure**. The test executable appears as a launch target, and CMake Tools exposes registered tests in its testing view.

## Command-line alternative

Every lab provides the same small interface:

```bash
make doctor
make test-phase-1
make test-phase-2
make test-phase-3
make test-phase-4
make test
```

The phased targets are cumulative unless a lab README states otherwise.
