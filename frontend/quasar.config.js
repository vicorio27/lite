import path from 'path';
import { configure } from 'quasar/wrappers';

export default configure((/* ctx */) => {
  return {
    boot: ['pinia', 'axios'],
    css: ['app.scss'],
    extras: ['roboto-font', 'material-icons'],
    build: {
      target: {
        browser: ['es2022', 'firefox115', 'chrome115', 'safari14'],
        node: 'node20',
      },
      vueRouterMode: 'hash',
      extendViteConf(viteConf) {
        viteConf.resolve.alias = {
          ...viteConf.resolve.alias,
          services: path.resolve('./src/services'),
          stores: path.resolve('./src/stores'),
        };
      },
    },
    devServer: {
      port: 3000,
      open: true,
      proxy: {
        '/api': {
          target: 'http://localhost:8080',
          changeOrigin: true,
          secure: false,
          configure: (proxy, options) => {
            proxy.on('error', (err, req, res) => {
              console.log('Proxy error:', err.message);
            });
            proxy.on('proxyReq', (proxyReq, req, res) => {
              console.log('Proxying:', req.method, req.url, '->', options.target + proxyReq.path);
            });
          },
        },
      },
    },
    framework: {
      config: {
        brand: {
          primary: '#1a237e',
          secondary: '#26a69a',
          accent: '#9c27b0',
          positive: '#21ba45',
          negative: '#c10015',
          info: '#31ccec',
          warning: '#f2c037',
        },
      },
      plugins: ['Notify', 'Dialog', 'Loading'],
    },
  };
});
