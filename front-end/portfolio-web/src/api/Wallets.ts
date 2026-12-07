import type { Wallet } from "../types/Wallet";
import client from "./client";

client.get<Wallet[]>("/wallets")