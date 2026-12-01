JAVA = java
JAVAC = javac
SRC_DIR = src
OUT_DIR = bin

SOURCES := ${shell find $(SRC_DIR) -name "*.java"}

clean:
	rm -rf $(OUT_DIR)

build: clean
	mkdir -p $(OUT_DIR)
	$(JAVAC) -d $(OUT_DIR) $(SOURCES)

run: build
	$(JAVA) -cp $(OUT_DIR) com.duncan.whosthatpokemon.MainRunner