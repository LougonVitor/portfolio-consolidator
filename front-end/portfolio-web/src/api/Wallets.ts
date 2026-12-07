import client from "./Client";
import type { Wallet } from "../types/Wallet";


export async function getWallets(): Promise<Wallet[]> {
    const response = await client.get<Wallet[]>("/wallets");
    return response.data;
}