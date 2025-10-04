(ns semantic-namespace.contract.error
  (:refer-clojure :exclude [def])
  (:require [clojure.spec.alpha :as s]
            [semantic-namespace.contract :as contract]
            [semantic-namespace.contract.docs :as docs]
            [semantic-namespace.contract.type :as contract.type]))

;; -----------------------------------------------------------------------------
;; SPECS
;; -----------------------------------------------------------------------------

(s/def :error/type qualified-keyword?)
(s/def :error/category qualified-keyword?)
(s/def :error/severity qualified-keyword?)
(s/def :error/domain qualified-keyword?)
(s/def :error/message string?)
(s/def :error/remediation qualified-keyword?)
(s/def :error/http-status pos-int?)
(s/def :error/caused-by (s/coll-of qualified-keyword?))

;; -----------------------------------------------------------------------------
;; DOCS
;; -----------------------------------------------------------------------------

(docs/def :error/type
  "Semantic classification describing the structural kind of error.
   Defines the failure semantics (invalid-input, timeout, forbidden, unavailable, etc).")

(docs/def :error/category
  "High-level grouping (user-error, system-error, integration-error, validation-error).
   Allows coarse-grain filtering and routing.")

(docs/def :error/severity
  "Indicates criticality (info, warning, error, fatal).
   Used by supervisors, retry logic, escalators, and monitoring.")

(docs/def :error/domain
  "Domain or subsystem where the error originates (auth, payments, products, etc).
   Enables isolation and domain-driven error analysis.")

(docs/def :error/message
  "Human-meaningful description of the failure. Not used for routing logic.")

(docs/def :error/remediation
  "Formal remediation strategy (retry, fix-input, escalate, recover, ignore).
   Enables automated decisioning or user guidance.")

(docs/def :error/http-status
  "If exposed externally, the HTTP status this error maps to.
   Optional; only used by endpoint alignment axioms.")

(docs/def :error/caused-by
  "Optional list of upstream semantic errors that can cause this error,
   enabling chain-tracing and causal DAG generation.")

;; -----------------------------------------------------------------------------
;; CONTRACT TYPE
;; -----------------------------------------------------------------------------

(contract.type/def #{:semantic-namespace/error}
  [:error/type
   :error/category
   :error/severity
   :error/domain
   :error/message
   :error/remediation
   ;; optional fields
   :error/http-status
   :error/caused-by]
  true)

;; -----------------------------------------------------------------------------
;; PUBLIC API
;; -----------------------------------------------------------------------------

(defn def
  [id opts]
  (let [id (if (coll? id) id #{id})]
    (contract/def (into #{:semantic-namespace/error} id) opts)))

(defn fetch
  [id]
  (contract/fetch (->> (if (coll? id) id #{id})
                       (into #{:semantic-namespace/error}))))

