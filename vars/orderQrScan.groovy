def call(String scanner, String command) {
    container(scanner) {
        int status = sh(returnStatus: true, script: "mkdir -p reports && " + command)
        if (status == 0) {
            return
        }
        if (status != 1 || !fileExists("reports/${scanner}.json")) {
            error("${scanner} failed to produce a report (exit ${status})")
        }
        if (!params.DEMO_MODE) {
            error("${scanner} reported findings")
        }
        unstable("${scanner} reported findings. Demo mode continues with an unstable build.")
    }
}
