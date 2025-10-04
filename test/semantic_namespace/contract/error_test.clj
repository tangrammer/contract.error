(ns semantic-namespace.contract.error-test
  (:require [clojure.test :refer (deftest testing is)]
            [semantic-namespace.contract :as contract]
            [semantic-namespace.contract.error :as subject]))
  
(deftest error-test
  (testing "define specs, predicate and triple"
    (contract/def
      #{:semantic-namespace/error
      :external.service/foo}
      {:rdf/iri "https://rdf.org/"})
))


