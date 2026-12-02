(ns aptologia.datos
  "Catálogo de datasets abiertos de Aptología. Cada entrada trae su página exacta en aptologia.com."
  (:require [clojure.data.json :as json]
            [clojure.java.io :as io]))

(defn todos
  []
  (with-open [r (io/reader (io/resource "catalogo.json"))]
    (json/read r :key-fn keyword)))

(defn pagina
  "Devuelve la URL canónica en aptologia.com para un slug."
  [slug]
  (or (:url (first (filter #(= (name slug) (name (:slug %))) (todos))))
      (throw (ex-info (str "slug no encontrado: " slug) {:slug slug}))))
