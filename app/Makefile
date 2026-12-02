setup: build-css
	./gradlew installDist

build: setup

lint:
	./gradlew checkstyleMain checkstyleTest

build-css:
	npm ci
	npm run build:css

start:
	npx --no concurrently --kill-others --names css,app \
		"npm run watch:css" \
		"APP_ENV=development ./gradlew run"

render-start:
	./build/install/app/bin/app
