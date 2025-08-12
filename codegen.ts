import type { CodegenConfig } from '@graphql-codegen/cli';

const config: CodegenConfig = {
  overwrite: true,
  schema: "http://localhost:3224/graphql",
  documents: ["src/**/*.graphql", "src/**/*.ts", "src/**/*.tsx"], // Agrega esto
  generates: {
    "src/graphql/schema.ts": {
      plugins: ["typescript", "typescript-resolvers", 'typescript-operations', 'typescript-react-apollo']
    },
    "./graphql.schema.json": {
      plugins: ["introspection"]
    }
  },
  config: {
    withHooks: true,
    withHOC: false,
    withComponent: false,
  },
};

export default config;
