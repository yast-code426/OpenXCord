/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import com.google.common.base.Preconditions;
import gnu.trove.map.TIntObjectMap;
import gnu.trove.map.TObjectIntMap;
import gnu.trove.map.hash.TIntObjectHashMap;
import gnu.trove.map.hash.TObjectIntHashMap;
import java.util.Arrays;
import java.util.function.Supplier;
import net.md_5.bungee.protocol.BadPacketException;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.TableMap;
import net.md_5.bungee.protocol.packet.Abilities;
import net.md_5.bungee.protocol.packet.BossBar;
import net.md_5.bungee.protocol.packet.Chat;
import net.md_5.bungee.protocol.packet.ClearTitles;
import net.md_5.bungee.protocol.packet.ClientChat;
import net.md_5.bungee.protocol.packet.ClientCommand;
import net.md_5.bungee.protocol.packet.ClientSettings;
import net.md_5.bungee.protocol.packet.Commands;
import net.md_5.bungee.protocol.packet.EncryptionRequest;
import net.md_5.bungee.protocol.packet.EncryptionResponse;
import net.md_5.bungee.protocol.packet.EntityEffect;
import net.md_5.bungee.protocol.packet.EntityMove;
import net.md_5.bungee.protocol.packet.EntityRemoveEffect;
import net.md_5.bungee.protocol.packet.EntityStatus;
import net.md_5.bungee.protocol.packet.FinishConfiguration;
import net.md_5.bungee.protocol.packet.GameState;
import net.md_5.bungee.protocol.packet.Handshake;
import net.md_5.bungee.protocol.packet.KeepAlive;
import net.md_5.bungee.protocol.packet.Kick;
import net.md_5.bungee.protocol.packet.Login;
import net.md_5.bungee.protocol.packet.LoginAcknowledged;
import net.md_5.bungee.protocol.packet.LoginPayloadRequest;
import net.md_5.bungee.protocol.packet.LoginPayloadResponse;
import net.md_5.bungee.protocol.packet.LoginRequest;
import net.md_5.bungee.protocol.packet.LoginSuccess;
import net.md_5.bungee.protocol.packet.PingPacket;
import net.md_5.bungee.protocol.packet.PlayerListHeaderFooter;
import net.md_5.bungee.protocol.packet.PlayerListItem;
import net.md_5.bungee.protocol.packet.PlayerListItemRemove;
import net.md_5.bungee.protocol.packet.PlayerListItemUpdate;
import net.md_5.bungee.protocol.packet.PlayerPosition;
import net.md_5.bungee.protocol.packet.PlayerPositionAndLook;
import net.md_5.bungee.protocol.packet.PluginMessage;
import net.md_5.bungee.protocol.packet.Respawn;
import net.md_5.bungee.protocol.packet.ScoreboardDisplay;
import net.md_5.bungee.protocol.packet.ScoreboardObjective;
import net.md_5.bungee.protocol.packet.ScoreboardScore;
import net.md_5.bungee.protocol.packet.ScoreboardScoreReset;
import net.md_5.bungee.protocol.packet.ServerData;
import net.md_5.bungee.protocol.packet.SetCompression;
import net.md_5.bungee.protocol.packet.StartConfiguration;
import net.md_5.bungee.protocol.packet.StatusRequest;
import net.md_5.bungee.protocol.packet.StatusResponse;
import net.md_5.bungee.protocol.packet.Subtitle;
import net.md_5.bungee.protocol.packet.SystemChat;
import net.md_5.bungee.protocol.packet.TabCompleteRequest;
import net.md_5.bungee.protocol.packet.TabCompleteResponse;
import net.md_5.bungee.protocol.packet.Team;
import net.md_5.bungee.protocol.packet.Title;
import net.md_5.bungee.protocol.packet.TitleTimes;
import net.md_5.bungee.protocol.packet.ViewDistance;

public enum Protocol {
    HANDSHAKE{
        {
            this.TO_SERVER.registerPacket(Handshake.class, Handshake::new, new ProtocolMapping[]{Protocol.map(4, 0)});
        }
    }
    ,
    GAME{
        {
            this.TO_CLIENT.registerPacket(KeepAlive.class, KeepAlive::new, new ProtocolMapping[]{Protocol.map(4, 0), Protocol.map(107, 31), Protocol.map(393, 33), Protocol.map(477, 32), Protocol.map(573, 33), Protocol.map(735, 32), Protocol.map(751, 31), Protocol.map(755, 33), Protocol.map(759, 30), Protocol.map(760, 32), Protocol.map(761, 31), Protocol.map(762, 35), Protocol.map(764, 36)});
            this.TO_CLIENT.registerPacket(Login.class, Login::new, new ProtocolMapping[]{Protocol.map(4, 1), Protocol.map(107, 35), Protocol.map(393, 37), Protocol.map(573, 38), Protocol.map(735, 37), Protocol.map(751, 36), Protocol.map(755, 38), Protocol.map(759, 35), Protocol.map(760, 37), Protocol.map(761, 36), Protocol.map(762, 40), Protocol.map(764, 41)});
            this.TO_CLIENT.registerPacket(Chat.class, Chat::new, new ProtocolMapping[]{Protocol.map(4, 2), Protocol.map(107, 15), Protocol.map(393, 14), Protocol.map(573, 15), Protocol.map(735, 14), Protocol.map(755, 15), Protocol.map(759, -1)});
            this.TO_CLIENT.registerPacket(Respawn.class, Respawn::new, new ProtocolMapping[]{Protocol.map(4, 7), Protocol.map(107, 51), Protocol.map(335, 52), Protocol.map(338, 53), Protocol.map(393, 56), Protocol.map(477, 58), Protocol.map(573, 59), Protocol.map(735, 58), Protocol.map(751, 57), Protocol.map(755, 61), Protocol.map(759, 59), Protocol.map(760, 62), Protocol.map(761, 61), Protocol.map(762, 65), Protocol.map(764, 67), Protocol.map(765, 69)});
            this.TO_CLIENT.registerPacket(BossBar.class, BossBar::new, new ProtocolMapping[]{Protocol.map(107, 12), Protocol.map(573, 13), Protocol.map(735, 12), Protocol.map(755, 13), Protocol.map(759, 10), Protocol.map(762, 11), Protocol.map(764, 10)});
            this.TO_CLIENT.registerPacket(EntityEffect.class, EntityEffect::new, new ProtocolMapping[]{Protocol.map(4, 29), Protocol.map(107, Integer.MIN_VALUE)});
            this.TO_CLIENT.registerPacket(EntityRemoveEffect.class, EntityRemoveEffect::new, new ProtocolMapping[]{Protocol.map(4, 30), Protocol.map(107, Integer.MIN_VALUE)});
            this.TO_CLIENT.registerPacket(PlayerListItem.class, PlayerListItem::new, new ProtocolMapping[]{Protocol.map(4, 56), Protocol.map(107, 45), Protocol.map(338, 46), Protocol.map(393, 48), Protocol.map(477, 51), Protocol.map(573, 52), Protocol.map(735, 51), Protocol.map(751, 50), Protocol.map(755, 54), Protocol.map(759, 52), Protocol.map(760, 55), Protocol.map(761, -1)});
            this.TO_CLIENT.registerPacket(TabCompleteResponse.class, TabCompleteResponse::new, new ProtocolMapping[]{Protocol.map(4, 58), Protocol.map(107, 14), Protocol.map(393, 16), Protocol.map(573, 17), Protocol.map(735, 16), Protocol.map(751, 15), Protocol.map(755, 17), Protocol.map(759, 14), Protocol.map(761, 13), Protocol.map(762, 15), Protocol.map(764, 16)});
            this.TO_CLIENT.registerPacket(ScoreboardObjective.class, ScoreboardObjective::new, new ProtocolMapping[]{Protocol.map(4, 59), Protocol.map(107, 63), Protocol.map(335, 65), Protocol.map(338, 66), Protocol.map(393, 69), Protocol.map(477, 73), Protocol.map(573, 74), Protocol.map(755, 83), Protocol.map(760, 86), Protocol.map(761, 84), Protocol.map(762, 88), Protocol.map(764, 90), Protocol.map(765, 92)});
            this.TO_CLIENT.registerPacket(ScoreboardScoreReset.class, ScoreboardScoreReset::new, new ProtocolMapping[]{Protocol.map(765, 66)});
            this.TO_CLIENT.registerPacket(ScoreboardScore.class, ScoreboardScore::new, new ProtocolMapping[]{Protocol.map(4, 60), Protocol.map(107, 66), Protocol.map(335, 68), Protocol.map(338, 69), Protocol.map(393, 72), Protocol.map(477, 76), Protocol.map(573, 77), Protocol.map(755, 86), Protocol.map(760, 89), Protocol.map(761, 87), Protocol.map(762, 91), Protocol.map(764, 93), Protocol.map(765, 95)});
            this.TO_CLIENT.registerPacket(ScoreboardDisplay.class, ScoreboardDisplay::new, new ProtocolMapping[]{Protocol.map(4, 61), Protocol.map(107, 56), Protocol.map(335, 58), Protocol.map(338, 59), Protocol.map(393, 62), Protocol.map(477, 66), Protocol.map(573, 67), Protocol.map(755, 76), Protocol.map(760, 79), Protocol.map(761, 77), Protocol.map(762, 81), Protocol.map(764, 83), Protocol.map(765, 85)});
            this.TO_CLIENT.registerPacket(Team.class, Team::new, new ProtocolMapping[]{Protocol.map(4, 62), Protocol.map(107, 65), Protocol.map(335, 67), Protocol.map(338, 68), Protocol.map(393, 71), Protocol.map(477, 75), Protocol.map(573, 76), Protocol.map(755, 85), Protocol.map(760, 88), Protocol.map(761, 86), Protocol.map(762, 90), Protocol.map(764, 92), Protocol.map(765, 94)});
            this.TO_CLIENT.registerPacket(PluginMessage.class, PluginMessage::new, new ProtocolMapping[]{Protocol.map(4, 63), Protocol.map(107, 24), Protocol.map(393, 25), Protocol.map(477, 24), Protocol.map(573, 25), Protocol.map(735, 24), Protocol.map(751, 23), Protocol.map(755, 24), Protocol.map(759, 21), Protocol.map(760, 22), Protocol.map(761, 21), Protocol.map(762, 23), Protocol.map(764, 24)});
            this.TO_CLIENT.registerPacket(Kick.class, Kick::new, new ProtocolMapping[]{Protocol.map(4, 64), Protocol.map(107, 26), Protocol.map(393, 27), Protocol.map(477, 26), Protocol.map(573, 27), Protocol.map(735, 26), Protocol.map(751, 25), Protocol.map(755, 26), Protocol.map(759, 23), Protocol.map(760, 25), Protocol.map(761, 23), Protocol.map(762, 26), Protocol.map(764, 27)});
            this.TO_CLIENT.registerPacket(Title.class, Title::new, new ProtocolMapping[]{Protocol.map(4, 69), Protocol.map(335, 71), Protocol.map(338, 72), Protocol.map(393, 75), Protocol.map(477, 79), Protocol.map(573, 80), Protocol.map(735, 79), Protocol.map(755, 89), Protocol.map(757, 90), Protocol.map(760, 93), Protocol.map(761, 91), Protocol.map(762, 95), Protocol.map(764, 97), Protocol.map(765, 99)});
            this.TO_CLIENT.registerPacket(ClearTitles.class, ClearTitles::new, new ProtocolMapping[]{Protocol.map(755, 16), Protocol.map(759, 13), Protocol.map(761, 12), Protocol.map(762, 14), Protocol.map(764, 15)});
            this.TO_CLIENT.registerPacket(Subtitle.class, Subtitle::new, new ProtocolMapping[]{Protocol.map(755, 87), Protocol.map(757, 88), Protocol.map(760, 91), Protocol.map(761, 89), Protocol.map(762, 93), Protocol.map(764, 95), Protocol.map(765, 97)});
            this.TO_CLIENT.registerPacket(SystemChat.class, SystemChat::new, new ProtocolMapping[]{Protocol.map(759, 95), Protocol.map(760, 98), Protocol.map(761, 96), Protocol.map(762, 100), Protocol.map(764, 103), Protocol.map(765, 105)});
            this.TO_CLIENT.registerPacket(TitleTimes.class, TitleTimes::new, new ProtocolMapping[]{Protocol.map(755, 90), Protocol.map(757, 91), Protocol.map(760, 94), Protocol.map(761, 92), Protocol.map(762, 96), Protocol.map(764, 98), Protocol.map(765, 100)});
            this.TO_CLIENT.registerPacket(PlayerListHeaderFooter.class, PlayerListHeaderFooter::new, new ProtocolMapping[]{Protocol.map(4, 71), Protocol.map(107, 72), Protocol.map(110, 71), Protocol.map(335, 73), Protocol.map(338, 74), Protocol.map(393, 78), Protocol.map(477, 83), Protocol.map(573, 84), Protocol.map(735, 83), Protocol.map(755, 94), Protocol.map(757, 95), Protocol.map(759, 96), Protocol.map(760, 99), Protocol.map(761, 97), Protocol.map(762, 101), Protocol.map(764, 104), Protocol.map(765, 106)});
            this.TO_CLIENT.registerPacket(EntityStatus.class, EntityStatus::new, new ProtocolMapping[]{Protocol.map(4, 26), Protocol.map(107, 27), Protocol.map(393, 28), Protocol.map(477, 27), Protocol.map(573, 28), Protocol.map(735, 27), Protocol.map(751, 26), Protocol.map(755, 27), Protocol.map(759, 24), Protocol.map(760, 26), Protocol.map(761, 25), Protocol.map(762, 28), Protocol.map(764, 29)});
            this.TO_CLIENT.registerPacket(Commands.class, Commands::new, new ProtocolMapping[]{Protocol.map(393, 17), Protocol.map(573, 18), Protocol.map(735, 17), Protocol.map(751, 16), Protocol.map(755, 18), Protocol.map(759, 15), Protocol.map(761, 14), Protocol.map(762, 16), Protocol.map(764, 17)});
            this.TO_CLIENT.registerPacket(GameState.class, GameState::new, new ProtocolMapping[]{Protocol.map(573, 31), Protocol.map(735, 30), Protocol.map(751, 29), Protocol.map(755, 30), Protocol.map(759, 27), Protocol.map(760, 29), Protocol.map(761, 28), Protocol.map(762, 31), Protocol.map(764, 32)});
            this.TO_CLIENT.registerPacket(ViewDistance.class, ViewDistance::new, new ProtocolMapping[]{Protocol.map(477, 65), Protocol.map(573, 66), Protocol.map(735, 65), Protocol.map(755, 74), Protocol.map(759, 73), Protocol.map(760, 76), Protocol.map(761, 75), Protocol.map(762, 79), Protocol.map(764, 81), Protocol.map(765, 83)});
            this.TO_CLIENT.registerPacket(ServerData.class, ServerData::new, new ProtocolMapping[]{Protocol.map(759, 63), Protocol.map(760, 66), Protocol.map(761, 65), Protocol.map(762, 69), Protocol.map(764, 71), Protocol.map(765, 73)});
            this.TO_CLIENT.registerPacket(PlayerListItemRemove.class, PlayerListItemRemove::new, new ProtocolMapping[]{Protocol.map(761, 53), Protocol.map(762, 57), Protocol.map(764, 59)});
            this.TO_CLIENT.registerPacket(PlayerListItemUpdate.class, PlayerListItemUpdate::new, new ProtocolMapping[]{Protocol.map(761, 54), Protocol.map(762, 58), Protocol.map(764, 60)});
            this.TO_CLIENT.registerPacket(StartConfiguration.class, StartConfiguration::new, new ProtocolMapping[]{Protocol.map(764, 101), Protocol.map(765, 103)});
            this.TO_SERVER.registerPacket(KeepAlive.class, KeepAlive::new, new ProtocolMapping[]{Protocol.map(4, 0), Protocol.map(107, 11), Protocol.map(335, 12), Protocol.map(338, 11), Protocol.map(393, 14), Protocol.map(477, 15), Protocol.map(735, 16), Protocol.map(755, 15), Protocol.map(759, 17), Protocol.map(760, 18), Protocol.map(761, 17), Protocol.map(762, 18), Protocol.map(764, 20), Protocol.map(765, 21)});
            this.TO_SERVER.registerPacket(Chat.class, Chat::new, new ProtocolMapping[]{Protocol.map(4, 1), Protocol.map(107, 2), Protocol.map(335, 3), Protocol.map(338, 2), Protocol.map(477, 3), Protocol.map(759, -1)});
            this.TO_SERVER.registerPacket(ClientCommand.class, ClientCommand::new, new ProtocolMapping[]{Protocol.map(759, 3), Protocol.map(760, 4)});
            this.TO_SERVER.registerPacket(ClientChat.class, ClientChat::new, new ProtocolMapping[]{Protocol.map(759, 4), Protocol.map(760, 5)});
            this.TO_SERVER.registerPacket(TabCompleteRequest.class, TabCompleteRequest::new, new ProtocolMapping[]{Protocol.map(4, 20), Protocol.map(107, 1), Protocol.map(335, 2), Protocol.map(338, 1), Protocol.map(393, 5), Protocol.map(477, 6), Protocol.map(759, 8), Protocol.map(760, 9), Protocol.map(761, 8), Protocol.map(762, 9), Protocol.map(764, 10)});
            this.TO_SERVER.registerPacket(ClientSettings.class, ClientSettings::new, new ProtocolMapping[]{Protocol.map(4, 21), Protocol.map(107, 4), Protocol.map(335, 5), Protocol.map(338, 4), Protocol.map(477, 5), Protocol.map(759, 7), Protocol.map(760, 8), Protocol.map(761, 7), Protocol.map(762, 8), Protocol.map(764, 9)});
            this.TO_SERVER.registerPacket(PluginMessage.class, PluginMessage::new, new ProtocolMapping[]{Protocol.map(4, 23), Protocol.map(107, 9), Protocol.map(335, 10), Protocol.map(338, 9), Protocol.map(393, 10), Protocol.map(477, 11), Protocol.map(755, 10), Protocol.map(759, 12), Protocol.map(760, 13), Protocol.map(761, 12), Protocol.map(762, 13), Protocol.map(764, 15), Protocol.map(765, 16)});
            this.TO_SERVER.registerPacket(StartConfiguration.class, StartConfiguration::new, new ProtocolMapping[]{Protocol.map(764, 11)});
        }
    }
    ,
    STATUS{
        {
            this.TO_CLIENT.registerPacket(StatusResponse.class, StatusResponse::new, new ProtocolMapping[]{Protocol.map(4, 0)});
            this.TO_CLIENT.registerPacket(PingPacket.class, PingPacket::new, new ProtocolMapping[]{Protocol.map(4, 1)});
            this.TO_SERVER.registerPacket(StatusRequest.class, StatusRequest::new, new ProtocolMapping[]{Protocol.map(4, 0)});
            this.TO_SERVER.registerPacket(PingPacket.class, PingPacket::new, new ProtocolMapping[]{Protocol.map(4, 1)});
        }
    }
    ,
    LOGIN{
        {
            this.TO_CLIENT.registerPacket(Kick.class, Kick::new, new ProtocolMapping[]{Protocol.map(4, 0)});
            this.TO_CLIENT.registerPacket(EncryptionRequest.class, EncryptionRequest::new, new ProtocolMapping[]{Protocol.map(4, 1)});
            this.TO_CLIENT.registerPacket(LoginSuccess.class, LoginSuccess::new, new ProtocolMapping[]{Protocol.map(4, 2)});
            this.TO_CLIENT.registerPacket(SetCompression.class, SetCompression::new, new ProtocolMapping[]{Protocol.map(4, 3)});
            this.TO_CLIENT.registerPacket(LoginPayloadRequest.class, LoginPayloadRequest::new, new ProtocolMapping[]{Protocol.map(393, 4)});
            this.TO_SERVER.registerPacket(LoginRequest.class, LoginRequest::new, new ProtocolMapping[]{Protocol.map(4, 0)});
            this.TO_SERVER.registerPacket(EncryptionResponse.class, EncryptionResponse::new, new ProtocolMapping[]{Protocol.map(4, 1)});
            this.TO_SERVER.registerPacket(LoginPayloadResponse.class, LoginPayloadResponse::new, new ProtocolMapping[]{Protocol.map(393, 2)});
            this.TO_SERVER.registerPacket(LoginAcknowledged.class, LoginAcknowledged::new, new ProtocolMapping[]{Protocol.map(764, 3)});
        }
    }
    ,
    CONFIGURATION{
        {
            this.TO_CLIENT.registerPacket(PluginMessage.class, PluginMessage::new, new ProtocolMapping[]{Protocol.map(764, 0)});
            this.TO_CLIENT.registerPacket(Kick.class, Kick::new, new ProtocolMapping[]{Protocol.map(764, 1)});
            this.TO_CLIENT.registerPacket(FinishConfiguration.class, FinishConfiguration::new, new ProtocolMapping[]{Protocol.map(764, 2)});
            this.TO_CLIENT.registerPacket(KeepAlive.class, KeepAlive::new, new ProtocolMapping[]{Protocol.map(764, 3)});
            this.TO_SERVER.registerPacket(ClientSettings.class, ClientSettings::new, new ProtocolMapping[]{Protocol.map(764, 0)});
            this.TO_SERVER.registerPacket(PluginMessage.class, PluginMessage::new, new ProtocolMapping[]{Protocol.map(764, 1)});
            this.TO_SERVER.registerPacket(FinishConfiguration.class, FinishConfiguration::new, new ProtocolMapping[]{Protocol.map(764, 2)});
            this.TO_SERVER.registerPacket(KeepAlive.class, KeepAlive::new, new ProtocolMapping[]{Protocol.map(764, 3)});
        }
    }
    ,
    BOT_CHECK{
        {
            this.TO_CLIENT.registerPacket(EntityMove.class, EntityMove::new, new ProtocolMapping[]{Protocol.map(4, 21), Protocol.map(107, 37), Protocol.map(335, 38), Protocol.map(393, 40), Protocol.map(573, 41), Protocol.map(735, 40), Protocol.map(751, 39), Protocol.map(755, 41), Protocol.map(759, 38), Protocol.map(760, 40), Protocol.map(761, 39), Protocol.map(762, 43), Protocol.map(764, 44)});
            this.TO_CLIENT.registerPacket(Abilities.class, Abilities::new, new ProtocolMapping[]{Protocol.map(4, 57), Protocol.map(107, 43), Protocol.map(338, 44), Protocol.map(393, 46), Protocol.map(477, 49), Protocol.map(573, 50), Protocol.map(735, 49), Protocol.map(751, 48), Protocol.map(755, 50), Protocol.map(759, 47), Protocol.map(760, 49), Protocol.map(761, 48), Protocol.map(762, 52), Protocol.map(764, 54)});
            this.TO_SERVER.registerPacket(ClientChat.class, ClientChat::new, new ProtocolMapping[]{Protocol.map(759, 4), Protocol.map(760, 5)});
            this.TO_SERVER.registerPacket(KeepAlive.class, KeepAlive::new, new ProtocolMapping[]{Protocol.map(4, 0), Protocol.map(107, 11), Protocol.map(335, 12), Protocol.map(338, 11), Protocol.map(393, 14), Protocol.map(477, 15), Protocol.map(735, 16), Protocol.map(755, 15), Protocol.map(759, 17), Protocol.map(760, 18), Protocol.map(761, 17), Protocol.map(762, 18), Protocol.map(764, 20), Protocol.map(765, 21)});
            this.TO_CLIENT.registerPacket(Kick.class, Kick::new, new ProtocolMapping[]{Protocol.map(4, 64), Protocol.map(107, 26), Protocol.map(393, 27), Protocol.map(477, 26), Protocol.map(573, 27), Protocol.map(735, 26), Protocol.map(751, 25), Protocol.map(755, 26), Protocol.map(759, 23), Protocol.map(760, 25), Protocol.map(761, 23), Protocol.map(762, 26), Protocol.map(764, 27)});
            this.TO_CLIENT.registerPacket(Respawn.class, Respawn::new, new ProtocolMapping[]{Protocol.map(4, 7), Protocol.map(107, 51), Protocol.map(335, 52), Protocol.map(338, 53), Protocol.map(393, 56), Protocol.map(477, 58), Protocol.map(573, 59), Protocol.map(735, 58), Protocol.map(751, 57), Protocol.map(755, 61), Protocol.map(759, 59), Protocol.map(760, 62), Protocol.map(761, 61), Protocol.map(762, 65), Protocol.map(764, 67), Protocol.map(765, 69)});
            this.TO_CLIENT.registerPacket(Chat.class, Chat::new, new ProtocolMapping[]{Protocol.map(4, 2), Protocol.map(107, 15), Protocol.map(393, 14), Protocol.map(573, 15), Protocol.map(735, 14), Protocol.map(755, 15), Protocol.map(759, -1)});
            this.TO_CLIENT.registerPacket(SystemChat.class, SystemChat::new, new ProtocolMapping[]{Protocol.map(759, 95), Protocol.map(760, 98), Protocol.map(761, 96), Protocol.map(762, 100), Protocol.map(764, 103), Protocol.map(765, 105)});
            this.TO_CLIENT.registerPacket(KeepAlive.class, KeepAlive::new, new ProtocolMapping[]{Protocol.map(4, 0), Protocol.map(107, 31), Protocol.map(393, 33), Protocol.map(477, 32), Protocol.map(573, 33), Protocol.map(735, 32), Protocol.map(751, 31), Protocol.map(755, 33), Protocol.map(759, 30), Protocol.map(760, 32), Protocol.map(761, 31), Protocol.map(762, 35), Protocol.map(764, 36)});
            this.TO_CLIENT.registerPacket(StartConfiguration.class, StartConfiguration::new, new ProtocolMapping[]{Protocol.map(764, 101), Protocol.map(765, 103)});
            this.TO_CLIENT.registerPacket(PlayerPositionAndLook.class, PlayerPositionAndLook::new, new ProtocolMapping[]{Protocol.map(4, 8), Protocol.map(107, 46), Protocol.map(338, 47), Protocol.map(393, 50), Protocol.map(477, 53), Protocol.map(573, 54), Protocol.map(735, 53), Protocol.map(751, 52), Protocol.map(755, 56), Protocol.map(759, 54), Protocol.map(760, 57), Protocol.map(761, 56), Protocol.map(762, 60), Protocol.map(764, 62)});
            this.TO_SERVER.registerPacket(PlayerPositionAndLook.class, PlayerPositionAndLook::new, new ProtocolMapping[]{Protocol.map(4, 6), Protocol.map(107, 13), Protocol.map(335, 15), Protocol.map(338, 14), Protocol.map(393, 17), Protocol.map(477, 18), Protocol.map(735, 19), Protocol.map(755, 18), Protocol.map(759, 20), Protocol.map(760, 21), Protocol.map(761, 20), Protocol.map(762, 21), Protocol.map(764, 23), Protocol.map(765, 24)});
            this.TO_SERVER.registerPacket(PlayerPosition.class, PlayerPosition::new, new ProtocolMapping[]{Protocol.map(4, 4), Protocol.map(107, 12), Protocol.map(335, 14), Protocol.map(338, 13), Protocol.map(393, 16), Protocol.map(477, 17), Protocol.map(735, 18), Protocol.map(755, 17), Protocol.map(759, 19), Protocol.map(760, 20), Protocol.map(761, 19), Protocol.map(762, 20), Protocol.map(764, 22), Protocol.map(765, 23)});
            this.TO_SERVER.registerPacket(ClientSettings.class, ClientSettings::new, new ProtocolMapping[]{Protocol.map(4, 21), Protocol.map(107, 4), Protocol.map(335, 5), Protocol.map(338, 4), Protocol.map(477, 5), Protocol.map(759, 7), Protocol.map(760, 8), Protocol.map(761, 7), Protocol.map(762, 8), Protocol.map(764, 9)});
            this.TO_SERVER.registerPacket(PluginMessage.class, PluginMessage::new, new ProtocolMapping[]{Protocol.map(4, 23), Protocol.map(107, 9), Protocol.map(335, 10), Protocol.map(338, 9), Protocol.map(393, 10), Protocol.map(477, 11), Protocol.map(755, 10), Protocol.map(759, 12), Protocol.map(760, 13), Protocol.map(761, 12), Protocol.map(762, 13), Protocol.map(764, 15), Protocol.map(765, 16)});
        }
    };

    public static final int MAX_PACKET_ID = 255;
    public final DirectionData TO_SERVER = new DirectionData(this, ProtocolConstants.Direction.TO_SERVER);
    public final DirectionData TO_CLIENT = new DirectionData(this, ProtocolConstants.Direction.TO_CLIENT);

    public static void main(String[] stringArray) {
        for (int n2 : ProtocolConstants.SUPPORTED_VERSION_IDS) {
            Protocol.dump(n2);
        }
    }

    private static void dump(int n2) {
        for (Protocol protocol : Protocol.values()) {
            Protocol.dump(n2, protocol);
        }
    }

    private static void dump(int n2, Protocol protocol) {
        Protocol.dump(n2, protocol.TO_CLIENT);
        Protocol.dump(n2, protocol.TO_SERVER);
    }

    private static void dump(int n2, DirectionData directionData) {
        for (int i2 = 0; i2 < 255; ++i2) {
            DefinedPacket definedPacket = directionData.createPacket(i2, n2);
            if (definedPacket == null) continue;
            System.out.println(n2 + " " + (Object)((Object)directionData.protocolPhase) + " " + (Object)((Object)directionData.direction) + " " + i2 + " " + definedPacket.getClass().getSimpleName());
        }
    }

    private static ProtocolMapping map(int n2, int n3) {
        return new ProtocolMapping(n2, n3);
    }

    private static class ProtocolMapping {
        private final int protocolVersion;
        private final int packetID;

        public ProtocolMapping(int n2, int n3) {
            this.protocolVersion = n2;
            this.packetID = n3;
        }

        public int getProtocolVersion() {
            return this.protocolVersion;
        }

        public int getPacketID() {
            return this.packetID;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof ProtocolMapping)) {
                return false;
            }
            ProtocolMapping protocolMapping = (ProtocolMapping)object;
            if (!protocolMapping.canEqual(this)) {
                return false;
            }
            if (this.getProtocolVersion() != protocolMapping.getProtocolVersion()) {
                return false;
            }
            return this.getPacketID() == protocolMapping.getPacketID();
        }

        protected boolean canEqual(Object object) {
            return object instanceof ProtocolMapping;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            n3 = n3 * 59 + this.getProtocolVersion();
            n3 = n3 * 59 + this.getPacketID();
            return n3;
        }

        public String toString() {
            return "Protocol.ProtocolMapping(protocolVersion=" + this.getProtocolVersion() + ", packetID=" + this.getPacketID() + ")";
        }
    }

    public static final class DirectionData {
        private final TableMap<ProtocolData> protocolsTable = new TableMap<ProtocolData>(ProtocolConstants.SUPPORTED_VERSION_IDS.get(ProtocolConstants.SUPPORTED_VERSION_IDS.size() - 1) + 1, ProtocolData.class);
        private final TIntObjectMap<ProtocolData> protocols = new TIntObjectHashMap<ProtocolData>();
        private final Protocol protocolPhase;
        private final ProtocolConstants.Direction direction;

        public DirectionData(Protocol protocol, ProtocolConstants.Direction direction) {
            this.protocolPhase = protocol;
            this.direction = direction;
            for (int n2 : ProtocolConstants.SUPPORTED_VERSION_IDS) {
                ProtocolData protocolData = new ProtocolData(n2);
                this.protocolsTable.put(n2, protocolData);
                this.protocols.put(n2, protocolData);
            }
        }

        private ProtocolData getProtocolData(int n2) {
            ProtocolData protocolData = this.protocolsTable.get(n2);
            if (protocolData == null && this.protocolPhase != GAME) {
                protocolData = this.protocolsTable.getFirstElement();
            }
            return protocolData;
        }

        public boolean hasPacket(int n2, boolean bl) {
            return n2 <= 255 || bl;
        }

        public boolean hasPacket(Class<? extends DefinedPacket> clazz, int n2) {
            ProtocolData protocolData = this.getProtocolData(n2);
            if (protocolData == null) {
                throw new BadPacketException("Unsupported protocol version");
            }
            return protocolData.packetMap.containsKey(clazz);
        }

        public final DefinedPacket createPacket(int n2, int n3) {
            return this.createPacket(n2, n3, true);
        }

        public final DefinedPacket createPacket(int n2, int n3, boolean bl) {
            ProtocolData protocolData = this.getProtocolData(n3);
            if (protocolData == null) {
                throw new BadPacketException("Unsupported protocol version " + n3);
            }
            if (n2 < 0) {
                throw new BadPacketException("Packet with id " + n2 + " outside of range ");
            }
            if (!this.hasPacket(n2, bl)) {
                if (ProtocolConstants.isBeforeOrEq(n3, 5)) {
                    return null;
                }
                throw new BadPacketException("Packet with id " + n2 + " outside of range ");
            }
            Supplier supplier = protocolData.packetConstructors[n2];
            return supplier == null ? null : (DefinedPacket)supplier.get();
        }

        private <P extends DefinedPacket> void registerPacket(Class<P> clazz, Supplier<P> supplier, ProtocolMapping ... protocolMappingArray) {
            int n2 = 0;
            Object object = protocolMappingArray[n2];
            for (int n3 : ProtocolConstants.SUPPORTED_VERSION_IDS) {
                Object object2;
                if (n3 < ((ProtocolMapping)object).protocolVersion) continue;
                if (((ProtocolMapping)object).protocolVersion < n3 && n2 + 1 < protocolMappingArray.length && ((ProtocolMapping)(object2 = protocolMappingArray[n2 + 1])).protocolVersion == n3) {
                    Preconditions.checkState(((ProtocolMapping)object2).packetID != ((ProtocolMapping)object).packetID, "Duplicate packet mapping (%s, %s)", ((ProtocolMapping)object).protocolVersion, ((ProtocolMapping)object2).protocolVersion);
                    object = object2;
                    ++n2;
                }
                if (((ProtocolMapping)object).packetID < 0) break;
                if (((ProtocolMapping)object).packetID == Integer.MIN_VALUE) continue;
                object2 = this.protocolsTable.get(n3);
                ((ProtocolData)object2).packetMap.put(clazz, ((ProtocolMapping)object).packetID);
                ((ProtocolData)object2).packetConstructors[((ProtocolMapping)object).packetID] = supplier;
            }
        }

        public final int getId(Class<? extends DefinedPacket> clazz, int n2) {
            ProtocolData protocolData = this.getProtocolData(n2);
            if (protocolData == null) {
                throw new BadPacketException("Unsupported protocol version: " + n2);
            }
            int n3 = protocolData.packetMap.get(clazz);
            Preconditions.checkArgument(protocolData.packetMap.getNoEntryValue() != n3, "Cannot get ID for packet %s in phase %s with direction %s for version ", clazz, (Object)this.protocolPhase, (Object)this.direction, (Object)n2);
            return n3;
        }

        public ProtocolConstants.Direction getDirection() {
            return this.direction;
        }
    }

    private static class ProtocolData {
        private final int protocolVersion;
        private final TObjectIntMap<Class<? extends DefinedPacket>> packetMap = new TObjectIntHashMap<Class<? extends DefinedPacket>>(255, 0.5f, -100);
        private final Supplier<? extends DefinedPacket>[] packetConstructors = new Supplier[255];

        public ProtocolData(int n2) {
            this.protocolVersion = n2;
        }

        public int getProtocolVersion() {
            return this.protocolVersion;
        }

        public TObjectIntMap<Class<? extends DefinedPacket>> getPacketMap() {
            return this.packetMap;
        }

        public Supplier<? extends DefinedPacket>[] getPacketConstructors() {
            return this.packetConstructors;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof ProtocolData)) {
                return false;
            }
            ProtocolData protocolData = (ProtocolData)object;
            if (!protocolData.canEqual(this)) {
                return false;
            }
            if (this.getProtocolVersion() != protocolData.getProtocolVersion()) {
                return false;
            }
            TObjectIntMap<Class<? extends DefinedPacket>> tObjectIntMap = this.getPacketMap();
            TObjectIntMap<Class<? extends DefinedPacket>> tObjectIntMap2 = protocolData.getPacketMap();
            if (tObjectIntMap == null ? tObjectIntMap2 != null : !((Object)tObjectIntMap).equals(tObjectIntMap2)) {
                return false;
            }
            return Arrays.deepEquals(this.getPacketConstructors(), protocolData.getPacketConstructors());
        }

        protected boolean canEqual(Object object) {
            return object instanceof ProtocolData;
        }

        public int hashCode() {
            int n2 = 59;
            int n3 = 1;
            n3 = n3 * 59 + this.getProtocolVersion();
            TObjectIntMap<Class<? extends DefinedPacket>> tObjectIntMap = this.getPacketMap();
            n3 = n3 * 59 + (tObjectIntMap == null ? 43 : ((Object)tObjectIntMap).hashCode());
            n3 = n3 * 59 + Arrays.deepHashCode(this.getPacketConstructors());
            return n3;
        }

        public String toString() {
            return "Protocol.ProtocolData(protocolVersion=" + this.getProtocolVersion() + ", packetMap=" + this.getPacketMap() + ", packetConstructors=" + Arrays.deepToString(this.getPacketConstructors()) + ")";
        }
    }
}

