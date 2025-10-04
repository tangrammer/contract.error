(ns semantic-namespace.contract.error.ontology)

;; -----------------------------------------------------------------------------
;; ERROR TYPES (structural semantics)
;; -----------------------------------------------------------------------------

(def error-types
  #{:error-type/invalid-input
    :error-type/validation-failed
    :error-type/not-found
    :error-type/conflict
    :error-type/unauthorized
    :error-type/forbidden
    :error-type/unavailable
    :error-type/timeout
    :error-type/internal
    :error-type/domain-failure})

;; -----------------------------------------------------------------------------
;; ERROR CATEGORIES (behavioral semantics)
;; -----------------------------------------------------------------------------

(def error-categories
  #{:error-category/user-error
    :error-category/system-error
    :error-category/domain-error
    :error-category/integration-error
    :error-category/validation-error})

;; -----------------------------------------------------------------------------
;; ERROR SEVERITY (criticality semantics)
;; -----------------------------------------------------------------------------

(def error-severity
  #{:error-severity/info
    :error-severity/warning
    :error-severity/error
    :error-severity/fatal})

;; -----------------------------------------------------------------------------
;; ERROR REMEDIATION (resolution semantics)
;; -----------------------------------------------------------------------------

(def error-remediation
  #{:remediation/fix-input
    :remediation/retry
    :remediation/recover
    :remediation/escalate
    :remediation/ignore})

;; -----------------------------------------------------------------------------
;; ERROR ATTRIBUTES (optional metadata semantics)
;; -----------------------------------------------------------------------------

(def error-attributes
  #{:error/http-status
    :error/caused-by})

;; -----------------------------------------------------------------------------
;; ONTOLOGY AGGREGATE
;; -----------------------------------------------------------------------------


