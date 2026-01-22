# === Variables ===
SRC_DIR = src
TEST_DIR = test
BIN_DIR = classes

JUNIT = lib/junit-console.jar
CLASSPATH = $(BIN_DIR):$(JUNIT)

SRC_FILES := $(shell find $(SRC_DIR) -name "*.java")
TEST_FILES := $(shell find $(TEST_DIR) -name "*.java")

# === Principles rules ===
all: compile

compile:
	@echo "==> Sources compilation..."
	mkdir -p $(BIN_DIR)
	javac -d $(BIN_DIR) $(SRC_FILES)

test: compile
	@echo "==> Tests compilation..."
	javac -cp $(CLASSPATH) -d $(BIN_DIR) $(TEST_FILES)
	@echo "==> JUnit tests execution..."
	java -jar $(JUNIT) --class-path $(CLASSPATH) --scan-class-path

clean:
	@echo "==> Cleaning..."
	rm -rf $(BIN_DIR)

run:
	@echo "==> Starting the main programme..."
	java -cp $(BIN_DIR) Main

.PHONY: all compile test clean run
