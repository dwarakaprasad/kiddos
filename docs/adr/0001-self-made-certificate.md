# Use a self-made certificate, installed once per device

Members reach the app by the server's IP address on the home network, and Check-ins must work offline. Browsers allow offline web apps only over HTTPS, and public certificate authorities do not issue certificates for private addresses. So each installation creates its own certificate authority, and every device must install and trust that authority's certificate once.

## Considered options

- **Plain HTTP by IP address**: nothing to install, but no offline Check-ins, and passwords and photos cross the Wi-Fi unencrypted.
- **DNS name with a Let's Encrypt certificate**: nothing to install on devices, but it depends on outside services and publishes the server's private address, which the owner did not want.

## Consequences

- Each new device needs a few minutes of setup.
- The server needs a fixed IP address. Changing it means issuing a new server certificate and replacing the shortcuts.
- The authority's private key is sensitive: devices trust whatever it signs. It must be readable only by the app and limited, where devices support it, to the home server's address.
