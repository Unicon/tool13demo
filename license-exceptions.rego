# Approved Category B licenses for tool13demo. trivy.yaml reads this file.
# Each rule records one approval and names a package and a license. The default check
# reports Category B without failing. A check that also fails on MEDIUM skips only these.
# Syntax: https://trivy.dev/docs/latest/guide/configuration/filtering/
# Form: # Package X may use MPL-2.0. Approved by <name, role> on <date>.
#   ignore { input.Type == "license"; input.PkgName == "X"; input.Name == "MPL-2.0" }

package trivy

default ignore = false

# JUnit Jupiter and JUnit Platform may use EPL-2.0. Approved by the Agent Foundation
# maintainers: a test-only tool.
ignore {
  input.Type == "license"
  startswith(input.PkgName, "org.junit.")
  input.Name == "EPL-2.0"
}

ignore {
  input.Type == "license"
  input.PkgName == "org.junit:junit-start"
  input.Name == "EPL-2.0"
}

# JaCoCo may use EPL-2.0. Approved by the Agent Foundation maintainers: a test-only tool.
ignore {
  input.Type == "license"
  startswith(input.PkgName, "org.jacoco:")
  input.Name == "EPL-2.0"
}

# axe-core may use MPL-2.0. Approved by the Agent Foundation maintainers: a test-only tool.
ignore {
  input.Type == "license"
  input.PkgName == "axe-core"
  input.Name == "MPL-2.0"
}

# @axe-core/playwright may use MPL-2.0. Approved by the Agent Foundation maintainers:
# a test-only tool.
ignore {
  input.Type == "license"
  input.PkgName == "@axe-core/playwright"
  input.Name == "MPL-2.0"
}
